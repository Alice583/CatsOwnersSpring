package com.example.Lab3.dto;

import com.example.Lab3.repository.Pet;
import jdk.jfr.DataAmount;
import lombok.Data;

import java.time.LocalDate;
import java.util.List;
import java.util.Set;
@Data
public class OwnerDto {
    private Long id;
    private String name;
    private LocalDate birthDate;
    private Set<Long> pets;
}