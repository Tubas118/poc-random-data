package com.lrock.java.utils;

import java.util.Collection;
import java.util.Map;

// NOTE: Nothing wrong with the Apache or Spring versions of collection utilities.
// I just didn't want to require a user of this library to need to bring any of that in.
public class CollectionTools {

    public static <T extends Collection<?>> boolean isEmpty(T source) {
        return source == null || source.isEmpty();
    }

    public static <T extends Map<?, ?>> boolean isEmpty(T source) {
        return source == null || source.isEmpty();
    }

}
