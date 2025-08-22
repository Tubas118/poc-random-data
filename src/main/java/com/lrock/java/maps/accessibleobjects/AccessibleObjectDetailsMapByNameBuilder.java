package com.lrock.java.maps.accessibleobjects;

import com.lrock.java.maps.MapException;
import com.lrock.java.utils.CollectionTools;
import lombok.NonNull;

import java.lang.annotation.Annotation;
import java.lang.reflect.AccessibleObject;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.List;
import java.util.Map;
import java.util.Objects;

public class AccessibleObjectDetailsMapByNameBuilder extends AccessibleObjectDetailsMapBuilder {

    private final Map<String, Class<? extends Annotation>> fieldToAnnotationMap;

    public AccessibleObjectDetailsMapByNameBuilder(@NonNull Map<String, Class<? extends Annotation>> fieldToAnnotationMap) {
        this(null, fieldToAnnotationMap);
    }

    public AccessibleObjectDetailsMapByNameBuilder(Class<? extends AccessibleObjectDetailsMap> mapClass, @NonNull Map<String, Class<? extends Annotation>> fieldToAnnotationMap) {
        super(mapClass);
        this.fieldToAnnotationMap = fieldToAnnotationMap;
    }

    @Override
    public <S, T extends AccessibleObjectDetailsMap> T buildFromClass(Class<S> source) throws MapException {
        return newMap();
    }

}
