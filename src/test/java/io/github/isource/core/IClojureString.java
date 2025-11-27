package io.github.isource.core;

import io.github.isource.annotation.ClojureFn;
import io.github.isource.annotation.ClojureNamespace;

@ClojureNamespace("clojure.string")
public interface IClojureString {

    String reverse(String str);

    String lowerCase(String str);

    @ClojureFn("upper-case")
    String upper(String str);
}
