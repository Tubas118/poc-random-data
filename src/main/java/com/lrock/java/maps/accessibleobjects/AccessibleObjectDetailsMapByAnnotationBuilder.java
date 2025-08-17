package com.lrock.java.maps.accessibleobjects;

import com.lrock.java.maps.MapException;
import lombok.NonNull;

import java.lang.annotation.Annotation;
import java.util.List;

public class AccessibleObjectDetailsMapByAnnotationBuilder extends AccessibleObjectDetailsMapBuilder {

    private final List<Class<? extends Annotation>> annotationClasses;

    public AccessibleObjectDetailsMapByAnnotationBuilder(@NonNull List<Class<? extends Annotation>> annotationClasses) {
        this(null, annotationClasses);
    }

    public AccessibleObjectDetailsMapByAnnotationBuilder(Class<? extends AccessibleObjectDetailsMap> mapClass, @NonNull List<Class<? extends Annotation>> annotationClasses) {
        super(mapClass);
        this.annotationClasses = annotationClasses.stream().toList();
    }

    @Override
    public <S, T extends AccessibleObjectDetailsMap> T buildFromClass(Class<S> source) throws MapException {
        return null;
    }

}
