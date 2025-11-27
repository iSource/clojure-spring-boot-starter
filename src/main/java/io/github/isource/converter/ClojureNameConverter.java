package io.github.isource.converter;

import org.apache.commons.lang3.StringUtils;

/**
 * Utility class for converting Java-style camelCase names to Clojure-style kebab-case names.
 * <p>
 * This class provides static methods to facilitate the transformation of naming conventions
 * between Java and Clojure, supporting interoperability and code generation scenarios where
 * consistent naming is required.
 * </p>
 */
public class ClojureNameConverter {

    /**
     * Converts a camelCase string to kebab-case.
     * <p>
     * This method splits the input camelCase string into its constituent words and joins them
     * using hyphens ('-'), then converts the result to lower case. This is useful for mapping
     * Java method or variable names to Clojure function or variable names.
     * </p>
     *
     * @param camelCase the input string in camelCase format
     * @return the converted string in kebab-case format
     */
    public static String toKebabCase(String camelCase) {
        String[] words = StringUtils.splitByCharacterTypeCamelCase(camelCase);
        return StringUtils.join(words, '-').toLowerCase();
    }
}
