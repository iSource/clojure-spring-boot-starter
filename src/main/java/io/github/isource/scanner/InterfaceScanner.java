package io.github.isource.scanner;

import org.springframework.beans.factory.annotation.AnnotatedBeanDefinition;
import org.springframework.context.annotation.ClassPathScanningCandidateComponentProvider;
import org.springframework.core.type.AnnotationMetadata;

/**
 * Specialized classpath scanner for detecting interface components in Spring applications.
 * <p>
 * This scanner extends {@link ClassPathScanningCandidateComponentProvider} and customizes the
 * candidate selection logic to identify only independent Java interfaces. It is typically used
 * in scenarios where dynamic proxying or interface-based registration is required, such as
 * automatic registration of Clojure interface proxies.
 * </p>
 */
public class InterfaceScanner extends ClassPathScanningCandidateComponentProvider {

    /**
     * Constructs an InterfaceScanner with the specified filter configuration.
     *
     * @param useDefaultFilters whether to use the default Spring filters
     */
    public InterfaceScanner(boolean useDefaultFilters) {
        super(useDefaultFilters);
    }

    /**
     * Determines whether the given bean definition represents a candidate interface component.
     * <p>
     * Only independent interfaces are considered candidates for registration.
     * </p>
     *
     * @param beanDefinition the annotated bean definition to evaluate
     * @return true if the bean definition is an independent interface, false otherwise
     */
    @Override
    protected boolean isCandidateComponent(AnnotatedBeanDefinition beanDefinition) {
        AnnotationMetadata metadata = beanDefinition.getMetadata();
        return metadata.isInterface() && metadata.isIndependent();
    }
}
