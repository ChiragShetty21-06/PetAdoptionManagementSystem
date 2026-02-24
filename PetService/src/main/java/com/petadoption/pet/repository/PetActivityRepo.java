package com.petadoption.pet.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.petadoption.pet.entity.PetActivity;

@Repository
public interface PetActivityRepo extends JpaRepository<PetActivity, Integer> {
    
}
