package com.petadoption.adoption.entity;

import java.time.LocalDate;

import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

@Entity
@Table(name="adoption_requests")
@Data
public class AdoptionRequest {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int requestId;

    private int adopterId;
    private int petId;

    @Enumerated(EnumType.STRING) 
    private AdoptionStatus status;

    private LocalDate requestDate;
}
