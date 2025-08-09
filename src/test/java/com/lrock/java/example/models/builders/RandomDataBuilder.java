package com.lrock.java.example.models.builders;

import lombok.Builder;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Type;
import java.util.*;

@Slf4j
public class RandomDataBuilder<T> {

    private static final Object[] NO_ARGS = new Object[] { };

    private final Class<T> clazz;

    private static final Map<Class<?>, List<Method>> classMethodMap = new HashMap<>();

    public RandomDataBuilder(Class<T> clazz) {
        this.clazz = clazz;
    }

    public T fullBuild() throws RandomBuilderException {
        try {
            T instance = clazz.getConstructor().newInstance(NO_ARGS);
            randomize(instance);
            return instance;
        }
        catch (NoSuchMethodException | InvocationTargetException | InstantiationException | IllegalAccessException ex) {
            throw new RandomBuilderException(ex);
        }
    }

    private void randomize(T instance) {
        Class<?> currentClass = instance.getClass();
        if (!classMethodMap.containsKey(currentClass)) {
            initClassMethodMapEntry(currentClass);
        }

        List<Method> setterMethods = classMethodMap.get(currentClass);
        setterMethods.forEach(setterMethod -> {
            log.info("name: {}, return type: {}, param type: {}", setterMethod.getName(), setterMethod.getGenericReturnType(), setterMethod.getGenericParameterTypes());
        });
    }

    private void initClassMethodMapEntry(Class<?> currentClass) {
        if (classMethodMap.containsKey(currentClass)) {
            return;
        }
        log.info("initClassMethodMapEntry: {}", currentClass.getSimpleName());
        Method[] classMethods = currentClass.getMethods();
        List<Method> setterMethods = Arrays.stream(classMethods)
                .filter(method -> method.getName().startsWith("set") && method.getGenericParameterTypes().length == 1)
                .toList();
        classMethodMap.put(currentClass, setterMethods);

        setterMethods.forEach(setterMethod -> {
            try {
                processSetterMethod(setterMethod);
            }
            catch (ClassNotFoundException ex) {
                log.error("Class not found: {}", ex.getMessage());
            }
        });
    }

    private void processSetterMethod(Method setterMethod) throws ClassNotFoundException {
        final Type paramType = setterMethod.getGenericParameterTypes()[0];
        final ClassComponents classComponents = checkType(paramType);
        if (isTypePrimitive(classComponents.clazz)) {
            log.info("--- name: {}, primitive: {}", setterMethod.getName(), classComponents.className);
        }
        else if (classComponents.clazz.isArray()) {
            initArrayOfClasses(classComponents);
        }
        else if (Collection.class.isAssignableFrom(classComponents.clazz)) {
            log.info("Collection class: {} - {}", classComponents.className, classComponents.typedClassName);
        }
        else {
            initClassMethodMapEntry(classComponents.clazz);
        }
    }

    private void initArrayOfClasses(ClassComponents classComponents) {
        log.info("initArrayOfClasses: {} - {}", classComponents.className, classComponents.typedClassName);
    }

    private boolean isTypePrimitive(Class<?> classType) {
        return classType.isPrimitive()
                || String.class == classType;
    }

    @Builder
    private record ClassComponents(String className, String typedClassName, Class<?> clazz, Class<?> typedClass) { }

    private ClassComponents checkType(Type paramType) throws ClassNotFoundException {
        final String typeName = paramType.getTypeName();
        final int genericIdx = typeName.indexOf("<");
        final String className = (genericIdx >= 0)
                ? typeName.substring(0, genericIdx)
                : typeName;
        final String typedClassName = (genericIdx >= 0)
                ? typeName.substring(genericIdx + 1, typeName.length() - 1)
                : null;
        final Class<?> clazz = (StringUtils.isNotEmpty(className))
                ? Class.forName(className)
                : null;
        final Class<?> typedClass = (StringUtils.isNotEmpty(typedClassName))
                ? Class.forName(typedClassName)
                : null;

        return ClassComponents.builder()
                .className(className)
                .typedClassName(typedClassName)
                .clazz(clazz)
                .typedClass(typedClass)
                .build();
    }

}
