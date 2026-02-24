package com.petadoption.adopter.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

@Entity
@Table(name="adopters")
@Data
public class Adopter {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int adopterId;
    
    private String name;
    private String address;
    private String email;
    private String phone;
    private String preference;

    private Boolean active = true;
}
