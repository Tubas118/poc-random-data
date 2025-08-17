package com.lrock.java.maps.accessibleobjects;

import com.lrock.java.maps.MapException;

import java.lang.reflect.AccessibleObject;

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
        return "";
    }

    protected <T extends AccessibleObjectDetailsMap> T newMap() throws MapException {
        return null;
    }
}
