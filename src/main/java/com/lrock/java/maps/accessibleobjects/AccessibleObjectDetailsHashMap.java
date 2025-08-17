package com.lrock.java.maps.accessibleobjects;

import com.lrock.java.maps.CaseInsensitiveKeyMap;
import com.lrock.java.maps.MapException;

import java.util.Map;

public class AccessibleObjectDetailsHashMap
        extends CaseInsensitiveKeyMap<AccessibleObjectDetails>
        implements AccessibleObjectDetailsMap {

    public AccessibleObjectDetailsHashMap() throws MapException {
    }

    @SuppressWarnings("rawtypes")
    public AccessibleObjectDetailsHashMap(Class<? extends Map> innerMapClass) throws MapException {
        super(innerMapClass);
    }

}
