package com.lrock.java.maps.accessibleobjects;

import com.lrock.java.maps.MapException;

import java.lang.reflect.AccessibleObject;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

public abstract class AccessibleObjectDetailsMapBuilder {

    protected final Class<? extends AccessibleObjectDetailsMap> mapClass;

    public AccessibleObjectDetailsMapBuilder() {
        this(null);
    }

    public AccessibleObjectDetailsMapBuilder(Class<? extends AccessibleObjectDetailsMap> mapClass) {
        this.mapClass = (mapClass != null)
                ? mapClass
                : AccessibleObjectDetailsHashMap.class;
    }

    public abstract <S, T extends AccessibleObjectDetailsMap> T buildFromClass(Class<S> source) throws MapException;

    protected <L extends AccessibleObject> String getName(L element) {
        if (element instanceof Method) {
            return ((Method) element).getName();
        }
        else if (element instanceof Field) {
            return ((Field) element).getName();
        }
        return "n/a";
    }

    protected <T extends AccessibleObjectDetailsMap> T newMap() throws MapException {
        try {
            return (T) mapClass.getDeclaredConstructor().newInstance();
        } catch (InstantiationException | IllegalAccessException | InvocationTargetException | NoSuchMethodException e) {
            throw new MapException("Map instantiation failed (2)", e);
        }
    }

    protected <L extends AccessibleObject> AccessibleObjectDetails.AccessibleObjectDetailsBuilder accessibleObjectDetailsFromElement(L element) {
        final Field field = (element instanceof Field) ? (Field) element : null;
        final Method method = (element instanceof Method) ? (Method) element : null;
        final String name = getName(element);

        return AccessibleObjectDetails.builder()
                .field(field)
                .method(method)
                .name(name);
    }
}
