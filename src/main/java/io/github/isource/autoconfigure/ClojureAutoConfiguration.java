package io.github.isource.autoconfigure;

import io.github.isource.core.ClojureAutoRegistrar;
import io.github.isource.core.ClojureRegistry;
import org.springframework.boot.autoconfigure.condition.ConditionalOnClass;
import org.springframework.boot.autoconfigure.condition.ConditionalOnMissingBean;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Import;

/**
 * Spring Boot auto-configuration for integrating Clojure support.
 * <p>
 * This configuration class automatically registers the necessary beans and components
 * required for Clojure interoperability within a Spring Boot application. It imports
 * {@link ClojureAutoRegistrar} to handle dynamic registration of Clojure interfaces and
 * ensures that a singleton instance of {@link ClojureRegistry} is available in the
 * application context, unless another bean of the same type is already defined.
 * </p>
 * <p>
 * The auto-configuration is activated only if {@link ClojureRegistry} is present on the classpath.
 * </p>
 */
@Configuration
@Import(ClojureAutoRegistrar.class)
@ConditionalOnClass(ClojureRegistry.class)
public class ClojureAutoConfiguration {

    /**
     * Defines a singleton bean for {@link ClojureRegistry}.
     * <p>
     * This bean provides the core registry for managing Clojure namespaces and functions
     * within the application. It is only created if no other {@link ClojureRegistry} bean
     * is present in the context.
     * </p>
     *
     * @return a new instance of ClojureRegistry
     */
    @Bean
    @ConditionalOnMissingBean
    public ClojureRegistry clojureRegistry() {
        return new ClojureRegistry();
    }
}
