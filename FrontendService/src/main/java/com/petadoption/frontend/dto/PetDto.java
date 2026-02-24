package com.petadoption.frontend.dto;

import lombok.Data;

@Data
public class PetDto {
    private int petId;
    private String name;
    private String type;
    private String breed;
    private Integer age;
    private String healthStatus;
    private String vaccinationStatus;
    private Boolean adoptionStatus;
}
