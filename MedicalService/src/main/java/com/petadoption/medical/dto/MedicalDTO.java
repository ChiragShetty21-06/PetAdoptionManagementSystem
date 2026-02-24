package com.petadoption.medical.dto;

import java.time.LocalDateTime;

import com.petadoption.medical.entity.MedicalRecord;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class MedicalDTO {
    private int recordId;
    private int petId;
    private String healthCondition;
    private String vaccinationStatus;
    private String treatmentDetails;
    private LocalDateTime lastCheckup;

    public static MedicalDTO from(MedicalRecord m) {
        return MedicalDTO.builder() 
                .recordId(m.getMedicalRecordId())
                .petId(m.getPetId())
                .healthCondition(m.getHealthCondition().name())
                .vaccinationStatus(m.getVaccinationStatus().name())
                .treatmentDetails(m.getTreatmentDetails())
                .lastCheckup(m.getLastCheckupDate())
                .build();
    }
}
