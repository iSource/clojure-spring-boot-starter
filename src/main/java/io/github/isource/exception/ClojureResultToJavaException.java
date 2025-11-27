package io.github.isource.exception;

/**
 * Exception thrown when a result from a Clojure function cannot be properly converted to a Java type.
 * <p>
 * This runtime exception is used to signal errors during the conversion of Clojure results to Java objects,
 * typically in integration scenarios where Clojure code is invoked from a Java application. It provides
 * multiple constructors for detailed error reporting, including support for exception chaining, suppression,
 * and stack trace writability.
 * </p>
 */
public class ClojureResultToJavaException extends RuntimeException {
    /**
     * Constructs a new exception with no detail message.
     */
    public ClojureResultToJavaException() {
        super();
    }

    /**
     * Constructs a new exception with the specified detail message.
     *
     * @param message the detail message
     */
    public ClojureResultToJavaException(String message) {
        super(message);
    }

    /**
     * Constructs a new exception with the specified detail message and cause.
     *
     * @param message the detail message
     * @param cause   the cause of the exception
     */
    public ClojureResultToJavaException(String message, Throwable cause) {
        super(message, cause);
    }

    /**
     * Constructs a new exception with the specified cause.
     *
     * @param cause the cause of the exception
     */
    public ClojureResultToJavaException(Throwable cause) {
        super(cause);
    }

    /**
     * Constructs a new exception with the specified detail message, cause, suppression enabled or disabled,
     * and writable stack trace enabled or disabled.
     *
     * @param message            the detail message
     * @param cause              the cause of the exception
     * @param enableSuppression  whether suppression is enabled or disabled
     * @param writableStackTrace whether the stack trace should be writable
     */
    protected ClojureResultToJavaException(String message, Throwable cause, boolean enableSuppression, boolean writableStackTrace) {
        super(message, cause, enableSuppression, writableStackTrace);
    }
}
