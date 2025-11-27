package io.github.isource.core;

import io.github.isource.annotation.ClojureNamespace;
import io.github.isource.scanner.InterfaceScanner;
import org.springframework.beans.factory.ListableBeanFactory;
import org.springframework.beans.factory.support.BeanDefinitionRegistry;
import org.springframework.boot.autoconfigure.AutoConfigurationPackages;
import org.springframework.context.annotation.ImportBeanDefinitionRegistrar;
import org.springframework.core.type.AnnotationMetadata;
import org.springframework.core.type.filter.AnnotationTypeFilter;

import java.util.List;

/**
 * ImportBeanDefinitionRegistrar implementation for automatic registration of Clojure interface proxies.
 * <p>
 * This class scans the application's base packages for interfaces annotated with {@link ClojureNamespace},
 * and registers a dynamic proxy bean for each such interface. The proxy enables seamless invocation of
 * Clojure functions from Java code, supporting integration between Spring Boot and Clojure.
 * <br>
 * The registration process uses {@link ClojureAutoProxy} to create proxies and injects the required
 * {@code clojureRegistry} bean for function resolution. If an interface cannot be loaded, an
 * {@link IllegalStateException} is thrown.
 * </p>
 */
public class ClojureAutoRegistrar implements ImportBeanDefinitionRegistrar {

    /**
     * Scans for interfaces annotated with {@link ClojureNamespace} and registers proxy beans for them.
     * <p>
     * Uses {@link InterfaceScanner} to find candidate components in the base packages determined by
     * {@link AutoConfigurationPackages}. For each interface found, a proxy bean is registered using
     * {@link ClojureAutoProxy} with the interface type and a reference to the {@code clojureRegistry} bean.
     * </p>
     *
     * @param annotationMetadata     metadata of the importing class
     * @param beanDefinitionRegistry the registry to register beans with
     */
    @Override
    public void registerBeanDefinitions(AnnotationMetadata annotationMetadata, BeanDefinitionRegistry beanDefinitionRegistry) {
        InterfaceScanner scanner = new InterfaceScanner(false);
        scanner.addIncludeFilter(new AnnotationTypeFilter(ClojureNamespace.class));

        List<String> basePackages = AutoConfigurationPackages.get((ListableBeanFactory) beanDefinitionRegistry);
        for (String basePackage : basePackages) {
            scanner.findCandidateComponents(basePackage).forEach(beanDefinition -> {
                try {
                    Class<?> type = Class.forName(beanDefinition.getBeanClassName());
                    if (type.isInterface()) {
                        beanDefinitionRegistry.registerBeanDefinition(
                                type.getSimpleName(),
                                org.springframework.beans.factory.support.BeanDefinitionBuilder
                                        .genericBeanDefinition(ClojureAutoProxy.class)
                                        .addConstructorArgValue(type)
                                        .addConstructorArgReference("clojureRegistry")
                                        .getBeanDefinition()
                        );
                    }
                } catch (ClassNotFoundException e) {
                    throw new IllegalStateException("Failed to load interface: " + beanDefinition.getBeanClassName(), e);
                }
            });
        }
    }
}
