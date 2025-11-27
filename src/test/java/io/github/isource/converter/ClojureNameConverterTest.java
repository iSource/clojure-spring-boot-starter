package io.github.isource.converter;

import org.junit.Test;

import static org.junit.Assert.*;

public class ClojureNameConverterTest {

    @Test
    public void toKebabCase() {
        assertEquals("my-function-name", ClojureNameConverter.toKebabCase("myFunctionName"));
        assertEquals("another-example", ClojureNameConverter.toKebabCase("AnotherExample"));
        assertEquals("simple", ClojureNameConverter.toKebabCase("simple"));
        assertEquals("with-numbers-123", ClojureNameConverter.toKebabCase("withNumbers123"));
        assertEquals("json-2-xml-converter", ClojureNameConverter.toKebabCase("json2xmlConverter"));
        assertEquals("to-2-d-array", ClojureNameConverter.toKebabCase("to2DArray"));
        assertEquals("to-25-d-array", ClojureNameConverter.toKebabCase("to25DArray"));
        assertEquals("to-2-d", ClojureNameConverter.toKebabCase("to2D"));
        assertEquals("to-25-d", ClojureNameConverter.toKebabCase("to25D"));
    }
}