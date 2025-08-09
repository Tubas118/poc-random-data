package com.lrock.java.example.models.builders;

import com.lrock.java.example.models.Person;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

public class RandomDataBuilderTests {

    @Test
    void testRandomPersonBuilder() {
        RandomDataBuilder<Person> personBuilder = new RandomDataBuilder<>(Person.class);
        Person person = personBuilder.fullBuild();
        assertThat(person).isNotNull();
    }

}
