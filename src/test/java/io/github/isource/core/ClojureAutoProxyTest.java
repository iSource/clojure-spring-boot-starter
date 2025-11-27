package io.github.isource.core;

import org.junit.Test;

import static org.junit.Assert.*;

public class ClojureAutoProxyTest {

    @Test
    public void getObject() throws Exception {
        ClojureRegistry registry = new ClojureRegistry();
        ClojureAutoProxy<IClojureString> proxy = new ClojureAutoProxy<>(IClojureString.class, registry);
        assertEquals("hello", proxy.getObject().lowerCase("Hello"));
    }

    @Test
    public void getObjectType() {
        ClojureRegistry registry = new ClojureRegistry();
        ClojureAutoProxy<IClojureString> proxy = new ClojureAutoProxy<>(IClojureString.class, registry);
        assertEquals(IClojureString.class, proxy.getObjectType());
    }
}