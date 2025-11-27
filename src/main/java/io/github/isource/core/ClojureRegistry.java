package io.github.isource.core;

import clojure.java.api.Clojure;
import clojure.lang.IFn;
import io.github.isource.exception.ClojureNamespaceNotFoundException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.concurrent.ConcurrentHashMap;

/**
 * Registry for managing Clojure namespaces and function references within a Java application.
 * <p>
 * This class provides mechanisms to ensure Clojure namespaces are loaded and to resolve Clojure functions
 * for invocation from Java code. It maintains internal caches for loaded namespaces and resolved functions
 * to optimize performance and avoid redundant loading. The registry is designed for integration scenarios
 * where dynamic interaction with Clojure code is required, such as in Spring Boot applications.
 * </p>
 */
public class ClojureRegistry {

    /**
     * Logger for runtime diagnostics and performance metrics.
     */
    private static final Logger log = LoggerFactory.getLogger(ClojureRegistry.class);

    /**
     * Cache for tracking loaded Clojure namespaces to prevent redundant loading.
     */
    private static final ConcurrentHashMap<String, Boolean> loadedNamespaces = new ConcurrentHashMap<>();
    /**
     * Cache for resolved Clojure function references to optimize repeated invocations.
     */
    private static final ConcurrentHashMap<String, IFn> fnCache = new ConcurrentHashMap<>();

    /**
     * Constant for the core Clojure namespace.
     */
    private static final String CLOJURE_CORE = "clojure.core";

    /**
     * Constructs a new ClojureRegistry and warms up the Clojure runtime environment.
     */
    public ClojureRegistry() {
        this.warmupClojureRuntime();
    }

    /**
     * Ensures that the specified Clojure namespace is loaded into the runtime.
     * <p>
     * If the namespace is not already loaded, it invokes the Clojure 'require' function to load it.
     * Throws {@link ClojureNamespaceNotFoundException} if loading fails.
     * </p>
     *
     * @param namespace the fully qualified Clojure namespace name
     */
    public void ensureNamespaceLoaded(String namespace) {
        loadedNamespaces.computeIfAbsent(namespace, ns -> {
            try {
                Clojure.var(CLOJURE_CORE, "require").invoke(Clojure.read(ns));
            } catch (Exception e) {
                throw new ClojureNamespaceNotFoundException("Failed to load Clojure namespace: " + ns, e);
            }
            return true;
        });
    }

    /**
     * Resolves a reference to a Clojure function within a specified namespace.
     * <p>
     * Ensures the namespace is loaded, then retrieves the function reference using Clojure's var mechanism.
     * Results are cached for efficient repeated access.
     * </p>
     *
     * @param namespace    the Clojure namespace containing the function
     * @param functionName the name of the Clojure function to resolve
     * @return the IFn reference to the Clojure function
     */
    public IFn resolveFn(String namespace, String functionName) {
        String key = namespace + "/" + functionName;
        return fnCache.computeIfAbsent(key, k -> {
            ensureNamespaceLoaded(namespace);
            return Clojure.var(namespace, functionName);
        });
    }

    /**
     * Warms up the Clojure runtime by preloading core functions and measuring startup time.
     * <p>
     * This method is called during registry construction to reduce latency for subsequent Clojure calls.
     * </p>
     */
    private void warmupClojureRuntime() {
        long start = System.currentTimeMillis();
        Clojure.var(CLOJURE_CORE, "require");
        Clojure.var(CLOJURE_CORE, "identity").invoke(null);
        long duration = System.currentTimeMillis() - start;
        log.info("Clojure runtime warmed up in {} ms", duration);
    }
}
