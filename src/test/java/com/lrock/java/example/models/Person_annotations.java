package com.lrock.java.example.models;

import com.lrock.java.randomization.annotations.FamilyNameAnnotation;
import com.lrock.java.randomization.annotations.GivenNameAnnotation;
import com.lrock.java.example.annotations.NonRandomDataAnnotation;
import lombok.Builder;
import lombok.Data;

@Builder
@Data
public class Person_annotations {

    @GivenNameAnnotation
    private String givenName;

    @FamilyNameAnnotation
    private String familyName;

    @NonRandomDataAnnotation
    private String memo;

}
