package io.github.isource.annotation;

import java.lang.annotation.*;

/**
 * Annotation to specify the Clojure namespace associated with a Java type.
 * <p>
 * This annotation should be applied to Java interfaces that are intended to be
 * mapped to Clojure namespaces. The value provided represents the fully qualified name
 * of the corresponding Clojure namespace. This enables integration and interoperability
 * between Java and Clojure codebases, facilitating dynamic invocation and registration
 * of Clojure functions from Java.
 * </p>
 */
@Target(ElementType.TYPE)
@Retention(RetentionPolicy.RUNTIME)
@Documented
public @interface ClojureNamespace {

    /**
     * Specifies the fully qualified Clojure namespace name.
     * <p>
     * Example: "myapp.core" or "clojure.string"
     * </p>
     *
     * @return the Clojure namespace name
     */
    String value();
}
