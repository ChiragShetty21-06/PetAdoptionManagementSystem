package com.petadoption.pet.dto;

import com.petadoption.pet.entity.Pet;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class PetDto {
    
    private int petId;
    private String name;
    private String type;
    private String breed;
    private Integer age;
    private String healthStatus;
    private String vaccinationStatus;
    private Boolean adoptionStatus;

    public static PetDto from (Pet p) {
        return PetDto.builder() 
                .petId(p.getPetId())
                .name(p.getName())
                .type(p.getType())
                .breed(p.getBreed())
                .age(p.getAge())
                .healthStatus(p.getHealthStatus().name())
                .vaccinationStatus(p.getVaccinationStatus().name())
                .adoptionStatus(p.getAdoptionStatus())
                .build();
    }
}
