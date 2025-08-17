package com.lrock.java.maps;

import com.lrock.java.utils.CollectionTools;
import lombok.Getter;
import lombok.NonNull;

import java.lang.reflect.InvocationTargetException;
import java.util.Collection;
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

    @SuppressWarnings({"unchecked","rawtypes"})
    public CaseInsensitiveKeyMap(Class<? extends Map> innerMapClass) throws MapException {
        try {
            this.innerMap = (innerMapClass != null)
                ? (Map<String, T>) innerMapClass.getDeclaredConstructor().newInstance()
                    : new HashMap<>();

            this.innerMapClass = (this.innerMap instanceof HashMap)
                    ? (Class<Map<String, T>>) this.innerMap.getClass()
                    : (Class<? extends Map<String, T>>) innerMapClass;
        }
        catch (NoSuchMethodException | InstantiationException | IllegalAccessException | InvocationTargetException ex) {
            throw new MapException("Map initialization failure", ex);
        }
    }

    @Override
    public int size() {
        return innerMap.size();
    }

    @Override
    public boolean isEmpty() {
        return innerMap.isEmpty();
    }

    @Override
    public boolean containsKey(Object key) {
        return innerMap.containsKey(caseInsensitiveKey(key));
    }

    @Override
    public boolean containsValue(Object value) {
        return innerMap.containsValue(value);
    }

    @Override
    public T get(Object key) {
        return innerMap.get(caseInsensitiveKey(key));
    }

    @Override
    public T put(String key, T value) {
        return innerMap.put(caseInsensitiveKey(key), value);
    }

    @Override
    public T remove(Object key) {
        return innerMap.remove(caseInsensitiveKey(key));
    }

    @Override
    public boolean remove(Object key, Object value) {
        return innerMap.remove(caseInsensitiveKey(key), value);
    }

    @Override
    @SuppressWarnings("ResultOfMethodCallIgnored")
    public void putAll(@NonNull Map<? extends String, ? extends T> source) {
        if (CollectionTools.isEmpty(source)) {
            return;
        }

        source.entrySet().stream().map(entry
                -> innerMap.put(caseInsensitiveKey(entry.getKey()), entry.getValue()));
    }

    @Override
    public void clear() {
        innerMap.clear();
    }

    @Override
    public @NonNull Set<String> keySet() {
        return innerMap.keySet();
    }

    @Override
    public @NonNull Collection<T> values() {
        return innerMap.values();
    }

    @Override
    public @NonNull Set<Entry<String, T>> entrySet() {
        return innerMap.entrySet();
    }

    private String caseInsensitiveKey(Object key) {
        return Optional.ofNullable(key)
                .map(Object::toString)
                .map(String::toLowerCase)
                .orElse(null);
    }

}
