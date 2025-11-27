package io.github.isource.core;

import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.junit4.SpringRunner;

import static org.junit.Assert.*;

/**
 * JUnit 4 unit tests for {@link ClojureAutoRegistrar}.
 */
@SpringBootTest
@RunWith(SpringRunner.class)
public class ClojureAutoRegistrarTest {

    @Autowired
    private IClojureString clojureString;

    @Test
    public void testProxyBeanIsRegistered() {
        assertNotNull("Proxy bean should be registered for annotated interface", clojureString);
        // Optionally, check that the bean is a proxy
        assertTrue("Bean should be a proxy", clojureString.getClass().getName().contains("Proxy"));
    }
}
