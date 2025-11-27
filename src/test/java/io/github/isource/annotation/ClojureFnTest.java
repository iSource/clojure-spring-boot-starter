package io.github.isource.annotation;

import org.junit.jupiter.api.Test;

import java.lang.reflect.Method;
import java.lang.annotation.Annotation;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for the {@link ClojureFn} annotation.
 */
class ClojureFnTest {

    /**
     * Example interface with a method annotated by {@link ClojureFn} for testing purposes.
     */
    interface ExampleInterface {
        @ClojureFn("camelCaseFunction")
        void exampleMethod();
    }

    @Test
    void testClojureFnAnnotationPresent() throws NoSuchMethodException {
        Method method = ExampleInterface.class.getMethod("exampleMethod");
        Annotation annotation = method.getAnnotation(ClojureFn.class);
        assertNotNull(annotation, "ClojureFn annotation should be present on exampleMethod");
    }

    @Test
    void testClojureFnValue() throws NoSuchMethodException {
        Method method = ExampleInterface.class.getMethod("exampleMethod");
        ClojureFn fn = method.getAnnotation(ClojureFn.class);
        assertEquals("camelCaseFunction", fn.value(), "ClojureFn value should match the expected function name");
    }
}

