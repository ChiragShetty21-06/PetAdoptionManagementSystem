package com.petadoption.frontend.dto;

import lombok.Data;

@Data
public class MedicalDto {
    private int recordId;
    private int petId;
    private String healthCondition;
    private String vaccinationStatus;
    private String treatmentDetails;
    private String lastCheckup;
}
