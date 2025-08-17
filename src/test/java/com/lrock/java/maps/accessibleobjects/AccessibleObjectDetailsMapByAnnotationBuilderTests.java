package com.lrock.java.maps.accessibleobjects;

import com.lrock.java.example.models.Person_annotations;
import com.lrock.java.maps.MapException;
import com.lrock.java.randomization.annotations.FamilyNameAnnotation;
import com.lrock.java.randomization.annotations.GivenNameAnnotation;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.lang.annotation.Annotation;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

public class AccessibleObjectDetailsMapByAnnotationBuilderTests {

    private Person_annotations person;

    @BeforeEach
    void init() {
        person = Person_annotations.builder()
                .familyName("Doe")
                .givenName("John")
                .build();
    }

    @Test
    void testAccessibleObjectDetailsMapByAnnotationBuilder() throws MapException {
        // given
        List<Class<? extends Annotation>> annotationClasses = List.of(
                FamilyNameAnnotation.class, GivenNameAnnotation.class
        );
        AccessibleObjectDetailsMapBuilder builder = new AccessibleObjectDetailsMapByAnnotationBuilder(annotationClasses);

        // when
        AccessibleObjectDetailsMap map = builder.buildFromClass(person.getClass());

        // then
        assertThat(map).isNotEmpty();
        assertThat(map.size()).isEqualTo(annotationClasses.size());
        annotationClasses.forEach(entry -> assertThat(map.containsValue(entry)));
    }

}
