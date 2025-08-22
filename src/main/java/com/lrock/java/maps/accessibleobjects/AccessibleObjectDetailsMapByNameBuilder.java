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
        T map = newMap();
        List<Field> fields = List.of(source.getDeclaredFields());
        List<Method> methods = List.of(source.getDeclaredMethods());

        addAccessibleObjectsByName(map, fields);
        addAccessibleObjectsByName(map, methods);

        return map;
    }

    private <L extends AccessibleObject> void addAccessibleObjectsByName(AccessibleObjectDetailsMap map, List<L> elements) {
        if (CollectionTools.isEmpty(elements)) {
            return;
        }

        List<AccessibleObjectDetails> matchedAccessibleObjects = elements.stream()
                .filter(element -> fieldToAnnotationMap.containsKey(getName(element)))
                .filter(Objects::nonNull)
                .map(this::accessibleObjectDetailsFromElement)
                .map(AccessibleObjectDetails.AccessibleObjectDetailsBuilder::build)
                .toList();

        matchedAccessibleObjects.forEach(matchedAccessibleObject -> map.put(matchedAccessibleObject.name, matchedAccessibleObject));
    }

}
