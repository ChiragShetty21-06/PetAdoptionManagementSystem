package com.petadoption.validation.dto;

import lombok.Data;

@Data
public class PetDto {
    private int petId;
    private String name;
    private String type;
    private Integer age;
}
