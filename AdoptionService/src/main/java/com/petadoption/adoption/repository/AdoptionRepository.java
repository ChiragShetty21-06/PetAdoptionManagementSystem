package com.petadoption.adoption.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.petadoption.adoption.entity.AdoptionRequest;

public interface AdoptionRepository extends JpaRepository<AdoptionRequest, Integer> {
    
}
