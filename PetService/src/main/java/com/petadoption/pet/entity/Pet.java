package com.petadoption.pet.entity;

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
@Table(name="Pets")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Pet {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int petId;

    @Column(nullable = false)
    private String name;

    @Column(nullable = false)
    private String type;

    @Column(nullable = false)
    private String breed;

    @Column(nullable = false)
    private int age;

    @Column
    @Enumerated(EnumType.STRING)
    private Health healthStatus = Health.NA;

    @Column
    @Enumerated(EnumType.STRING)
    private Vaccine vaccinationStatus = Vaccine.PENDING;

    @Column
    private Boolean adoptionStatus = false;

    @Column
    private LocalDateTime lastUpdated = LocalDateTime.now();

    public enum Health {
        GOOD, BAD, NA
    }

    public enum Vaccine {
        PENDING, COMPLETED, INPROGRESS
    }
    
}
