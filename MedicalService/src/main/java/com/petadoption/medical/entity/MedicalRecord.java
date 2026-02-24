package com.petadoption.medical.entity;

import java.time.LocalDateTime;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name="medical_record")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class MedicalRecord {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int medicalRecordId;

    @Column(nullable = false)
    private int petId;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Health healthCondition = Health.NA;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private VaccinationStatus vaccinationStatus = VaccinationStatus.PENDING;

    @Column
    private String treatmentDetails;

    @Column
    private LocalDateTime lastCheckupDate = LocalDateTime.now();

    public enum Health {
        Good, Normal, Bad, NA
    }

    public enum VaccinationStatus {
        PENDING, INPROGRESS, COMPLETE
    }
}
