package io.github.isource.core;

import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.junit4.SpringRunner;

import static org.junit.Assert.*;

@SpringBootTest
@RunWith(SpringRunner.class)
public class IClojureStringTest {

    @Autowired
    private IClojureString clojureString;

    @Test
    public void reverse() {
        assertEquals("olleh", clojureString.reverse("hello"));
    }

    @Test
    public void lowerCase() {
        assertEquals("hello", clojureString.lowerCase("Hello"));
    }

    @Test
    public void upper() {
        assertEquals("HELLO", clojureString.upper("hello"));
    }
}