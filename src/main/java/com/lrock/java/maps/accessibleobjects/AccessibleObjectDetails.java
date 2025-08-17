package com.lrock.java.maps.accessibleobjects;

import lombok.Builder;

import java.lang.annotation.Annotation;
import java.lang.reflect.Field;
import java.lang.reflect.Method;

@Builder(toBuilder = true)
public class AccessibleObjectDetails {
    public final String name;
    public final Field field;
    public final Method method;
    public final Class<? extends Annotation> annotation;
}
