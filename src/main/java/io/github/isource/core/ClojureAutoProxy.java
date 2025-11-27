package io.github.isource.core;

import clojure.lang.IFn;
import io.github.isource.annotation.ClojureFn;
import io.github.isource.annotation.ClojureNamespace;
import io.github.isource.converter.ClojureNameConverter;
import io.github.isource.exception.ClojureResultToJavaException;
import org.springframework.beans.factory.FactoryBean;

import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;

/**
 * FactoryBean implementation for creating dynamic proxies that delegate method calls to Clojure functions.
 * <p>
 * This class enables seamless integration between Java interfaces and Clojure namespaces by dynamically
 * mapping Java method invocations to corresponding Clojure functions. The proxy is created for a given
 * interface annotated with {@link ClojureNamespace}, and each method can be mapped to a Clojure function
 * either via the {@link ClojureFn} annotation or by converting the method name to kebab-case.
 * <br>
 * The result of the Clojure function invocation is converted to the expected Java type using the
 * <code>clojure.java.data/to-java</code> function. Any conversion errors are wrapped in a
 * {@link ClojureResultToJavaException}.
 * </p>
 *
 * @param <T> the type of the interface to proxy
 */
public class ClojureAutoProxy<T> implements FactoryBean<T> {

    /**
     * The Java interface type to be proxied.
     */
    private final Class<T> type;
    /**
     * The registry for resolving Clojure functions.
     */
    private final ClojureRegistry registry;
    /**
     * The Clojure namespace associated with the interface.
     */
    private final String namespace;

    /**
     * Constructs a ClojureAutoProxy for the specified interface and registry.
     *
     * @param type     the Java interface type annotated with {@link ClojureNamespace}
     * @param registry the registry for resolving Clojure functions
     */
    public ClojureAutoProxy(Class<T> type, ClojureRegistry registry) {
        this.type = type;
        this.registry = registry;
        this.namespace = type.getAnnotation(ClojureNamespace.class).value();
    }

    /**
     * Creates a dynamic proxy instance for the specified interface.
     *
     * @return a proxy instance implementing the interface
     * @throws Exception if proxy creation fails
     */
    @Override
    public T getObject() throws Exception {
        return (T) Proxy.newProxyInstance(type.getClassLoader(),
                new Class[]{type},
                new ClojureInvocationHandler());
    }

    /**
     * Returns the type of the proxied object.
     *
     * @return the interface type
     */
    @Override
    public Class<?> getObjectType() {
        return type;
    }

    /**
     * InvocationHandler implementation that delegates method calls to Clojure functions.
     */
    private class ClojureInvocationHandler implements InvocationHandler {

        /**
         * Invokes the corresponding Clojure function for the given Java method.
         * <p>
         * Resolves the function name using the {@link ClojureFn} annotation if present, otherwise
         * converts the method name to kebab-case. The result is converted to the expected Java type
         * using <code>clojure.java.data/to-java</code>. Any conversion errors are wrapped in a
         * {@link ClojureResultToJavaException}.
         * </p>
         *
         * @param proxy  the proxy instance
         * @param method the method being invoked
         * @param args   the arguments for the method
         * @return the result of the Clojure function invocation, converted to the expected Java type
         * @throws Throwable if invocation or conversion fails
         */
        @Override
        public Object invoke(Object proxy, Method method, Object[] args) throws Throwable {
            String clojureFnName = getClojureFnName(method);
            IFn fn = registry.resolveFn(namespace, clojureFnName);
            IFn toJava = registry.resolveFn("clojure.java.data", "to-java");
            Object rawResult = (args == null || args.length == 0) ? fn.invoke() : fn.applyTo(clojure.lang.RT.seq(args));
            Class<?> returnType = method.getReturnType();
            try {
                return toJava.invoke(returnType, rawResult);
            } catch (Throwable t) {
                String msg = String.format(
                        "Failed to convert Clojure result for %s.%s (expected %s, got %s)",
                        namespace,
                        clojureFnName,
                        method.getReturnType().getName(),
                        rawResult == null ? "null" : rawResult.getClass().getName());
                throw new ClojureResultToJavaException(msg, t);
            }
        }
    }

    /**
     * Resolves the Clojure function name for a given Java method.
     * <p>
     * Uses the {@link ClojureFn} annotation if present; otherwise, converts the method name to kebab-case.
     * </p>
     *
     * @param method the Java method
     * @return the corresponding Clojure function name
     */
    private static String getClojureFnName(Method method) {
        ClojureFn clojureFnAnnotation = method.getAnnotation(ClojureFn.class);
        if (clojureFnAnnotation != null) {
            return clojureFnAnnotation.value();
        } else {
            return ClojureNameConverter.toKebabCase(method.getName());
        }
    }
}
