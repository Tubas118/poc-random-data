package com.lrock.java.maps.accessibleobjects;

import com.lrock.java.example.models.Person_annotations;
import com.lrock.java.maps.CaseInsensitiveKeyMap;
import com.lrock.java.maps.MapException;
import com.lrock.java.randomization.annotations.FamilyNameAnnotation;
import com.lrock.java.randomization.annotations.GivenNameAnnotation;
import com.lrock.java.utils.CollectionTools;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.lang.annotation.Annotation;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.stream.Collectors;

import static org.assertj.core.api.Assertions.assertThat;

public class AccessibleObjectDetailsMapByNameBuilderTests {

    private Person_annotations person;

    @BeforeEach
    void init() {
        person = Person_annotations.builder()
                .familyName("Doe")
                .givenName("John")
                .build();
    }

    @Test
    void testAccessibleObjectDetailsMapByNameBuilder() throws MapException {
        // given
        Map<String, Class<? extends Annotation>> fieldToAnnotationMap = new CaseInsensitiveKeyMap<>();
        fieldToAnnotationMap.put("givenName", GivenNameAnnotation.class);
        fieldToAnnotationMap.put("firstName", GivenNameAnnotation.class);
        fieldToAnnotationMap.put("lastName", FamilyNameAnnotation.class);
        fieldToAnnotationMap.put("familyName", FamilyNameAnnotation.class);

        // -- sanity check
        assertThat(fieldToAnnotationMap).containsKey("givenname");
        assertThat(fieldToAnnotationMap).containsKey("FAMILYNAME");

        // -- and
        Map<Class<? extends Annotation>, String> distinctAnnotations = flipMapKeysAndValues(fieldToAnnotationMap);

        // -- and
        AccessibleObjectDetailsMapBuilder builder = new AccessibleObjectDetailsMapByNameBuilder(fieldToAnnotationMap);

        // when
        AccessibleObjectDetailsMap map = builder.buildFromClass(person.getClass());

        // then
        assertThat(map).isNotEmpty();
        assertThat(map.size()).isEqualTo(distinctAnnotations.size());
    }

    private <K, V> Map<V, K> flipMapKeysAndValues(Map<K, V> source) {
        if (CollectionTools.isEmpty(source)) {
            return Collections.emptyMap();
        }

        return source.entrySet()
                .stream()
                .collect(Collectors.toMap(Map.Entry::getValue, Map.Entry::getKey,
                        (oldValue, newValue) -> oldValue, LinkedHashMap::new));
    }

}
