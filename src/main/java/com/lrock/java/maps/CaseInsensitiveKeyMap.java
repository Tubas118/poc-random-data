package com.lrock.java.maps;

import com.lrock.java.utils.CollectionTools;
import lombok.Getter;
import lombok.NonNull;

import java.lang.reflect.InvocationTargetException;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;
import java.util.Set;

public class CaseInsensitiveKeyMap<T> implements Map<String, T> {

    private final Map<String, T> innerMap;

    @Getter
    private final Class<? extends Map<String, T>> innerMapClass;

    public CaseInsensitiveKeyMap() throws MapException {
        this(null);
    }

    @SuppressWarnings({"rawtypes"})
    public CaseInsensitiveKeyMap(Class<? extends Map> innerMapClass) throws MapException {
        this.innerMap = null;
        this.innerMapClass = null;
    }

    @Override
    public int size() {
        return -1;
    }

    @Override
    public boolean isEmpty() {
        return true;
    }

    @Override
    public boolean containsKey(Object key) {
        return false;
    }

    @Override
    public boolean containsValue(Object value) {
        return false;
    }

    @Override
    public T get(Object key) {
        return null;
    }

    @Override
    public T put(String key, T value) {
        return null;
    }

    @Override
    public T remove(Object key) {
        return null;
    }

    @Override
    public boolean remove(Object key, Object value) {
        return false;
    }

    @Override
    public void putAll(@NonNull Map<? extends String, ? extends T> source) {
    }

    @Override
    public void clear() {
    }

    @Override
    public @NonNull Set<String> keySet() {
        return Collections.emptySet();
    }

    @Override
    public @NonNull Collection<T> values() {
        return Collections.emptyList();
    }

    @Override
    public @NonNull Set<Entry<String, T>> entrySet() {
        return Collections.emptySet();
    }

}
