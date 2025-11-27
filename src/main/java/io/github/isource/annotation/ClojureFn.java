package io.github.isource.annotation;

import java.lang.annotation.*;

/**
 * Annotation to specify the Clojure function associated with a Java method.
 * <p>
 * This annotation should be applied to Java methods that are intended to be mapped to
 * Clojure functions. The value provided represents the name of the corresponding Clojure
 * function within a namespace. This facilitates dynamic invocation and integration of
 * Clojure functions from Java code, supporting seamless interoperability between the two
 * languages.
 * </p>
 */
@Target(ElementType.METHOD)
@Retention(RetentionPolicy.RUNTIME)
@Documented
public @interface ClojureFn {

    /**
     * Specifies the name of the Clojure function to be mapped.
     * <p>
     * Example: "split" or "join"
     * </p>
     *
     * @return the Clojure function name
     */
    String value();
}
