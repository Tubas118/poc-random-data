package com.lrock.java.example.models;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.util.Currency;

@Builder
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Position {
    private String title;
    private LocalDate startDate;
    private LocalDate endData;
    private Currency salary;
    private Address officeAddress;
}
