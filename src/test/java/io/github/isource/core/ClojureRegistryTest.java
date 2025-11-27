package io.github.isource.core;

import clojure.lang.IFn;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ClojureRegistryTest {

    @Test
    void ensureNamespaceLoaded() {
        ClojureRegistry registry = new ClojureRegistry();
        registry.ensureNamespaceLoaded("clojure.string");
    }

    @Test
    void testEnsureNamespaceLoaded_NonExistentNamespace() {
        ClojureRegistry registry = new ClojureRegistry();
        Exception exception = assertThrows(Exception.class, () -> {
            registry.ensureNamespaceLoaded("non.existent.namespace");
        });
        String expectedMessage = "Failed to load Clojure namespace";
        String actualMessage = exception.getMessage();
        assertTrue(actualMessage.contains(expectedMessage));
    }

    @Test
    void resolveFn() {
        ClojureRegistry registry = new ClojureRegistry();
        IFn fn = registry.resolveFn("clojure.string", "upper-case");
        assertNotNull(fn);
        assertEquals("HELLO", fn.invoke("hello"));
    }
}