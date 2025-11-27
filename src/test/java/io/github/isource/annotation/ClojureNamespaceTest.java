package io.github.isource.annotation;

import org.junit.jupiter.api.Test;

import java.lang.annotation.Annotation;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for the {@link ClojureNamespace} annotation.
 */
class ClojureNamespaceTest {

    /**
     * Example interface annotated with {@link ClojureNamespace} for testing purposes.
     */
    @ClojureNamespace("example.camelCaseNamespace")
    interface ExampleInterface {
    }

    @Test
    void testClojureNamespaceAnnotationPresent() {
        Annotation annotation = ExampleInterface.class.getAnnotation(ClojureNamespace.class);
        assertNotNull(annotation, "ClojureNamespace annotation should be present on ExampleInterface");
    }

    @Test
    void testClojureNamespaceValue() {
        ClojureNamespace ns = ExampleInterface.class.getAnnotation(ClojureNamespace.class);
        assertEquals("example.camelCaseNamespace", ns.value(), "ClojureNamespace value should match the expected namespace");
    }
}

