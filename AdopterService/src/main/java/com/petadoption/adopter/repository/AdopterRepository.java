package com.petadoption.adopter.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.petadoption.adopter.entity.Adopter;

public interface AdopterRepository extends JpaRepository<Adopter, Integer> {
    Optional<Adopter> findByEmail(String email);
}
