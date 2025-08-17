package com.lrock.java.maps.accessibleobjects;

import com.lrock.java.maps.MapException;
import com.lrock.java.utils.CollectionTools;
import lombok.NonNull;

import java.lang.annotation.Annotation;
import java.lang.reflect.AccessibleObject;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.List;
import java.util.Objects;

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
        T map = newMap();
        List<Field> fields = List.of(source.getDeclaredFields());
        List<Method> methods = List.of(source.getDeclaredMethods());

        addAccessibleObjectsByAnnotations(map, fields);
        addAccessibleObjectsByAnnotations(map, methods);

        return map;
    }

    private <L extends AccessibleObject> void addAccessibleObjectsByAnnotations(AccessibleObjectDetailsMap map, List<L> elements) {
        if (CollectionTools.isEmpty(elements)) {
            return;
        }

        List<AccessibleObjectDetails> matchedAccessibleObjects = elements.stream()
                .map(this::findMatchingAnnotation)
                .filter(Objects::nonNull)
                .toList();

        matchedAccessibleObjects.forEach(matchedAccessibleObject -> map.put(matchedAccessibleObject.name, matchedAccessibleObject));
    }

    private <L extends AccessibleObject> AccessibleObjectDetails findMatchingAnnotation(L element) {
        final Class<? extends Annotation> matchingAnnotation = annotationClasses.stream()
                .filter(element::isAnnotationPresent)
                .findFirst()
                .orElse(null);

        if (matchingAnnotation != null) {
            return accessibleObjectDetailsFromElement(element)
                    .annotation(matchingAnnotation)
                    .build();
        }

        return null;
    }

}
