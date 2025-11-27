package io.github.isource.autoconfigure;

import io.github.isource.core.ClojureRegistry;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.context.ApplicationContext;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.test.context.junit4.SpringRunner;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link ClojureAutoConfiguration}.
 */
@SpringBootTest
@RunWith(SpringRunner.class)
public class ClojureAutoConfigurationTest {

    @Autowired
    private ApplicationContext context;

    @Test
    public void testClojureRegistryBeanExists() {
        ClojureRegistry registry = context.getBean(ClojureRegistry.class);
        assertNotNull(registry, "ClojureRegistry bean should be created by auto-configuration");
    }

    @Test
    public void testClojureRegistryBeanIsSingleton() {
        ClojureRegistry registry1 = context.getBean(ClojureRegistry.class);
        ClojureRegistry registry2 = context.getBean(ClojureRegistry.class);
        assertSame(registry1, registry2, "ClojureRegistry bean should be a singleton");
    }

    @Test
    public void testNoDuplicateClojureRegistryBean() {
        String[] beanNames = context.getBeanNamesForType(ClojureRegistry.class);
        assertEquals(1, beanNames.length, "Only one ClojureRegistry bean should exist");
    }
}
