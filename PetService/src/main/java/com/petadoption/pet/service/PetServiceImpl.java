package com.petadoption.pet.service;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.petadoption.pet.dto.PetDto;
import com.petadoption.pet.entity.Pet;
import com.petadoption.pet.repository.PetRepository;

@Service
public class PetServiceImpl implements PetService{

    @Autowired
    private PetRepository petRepository;

    @Override
    public Pet save(PetDto p) {
        Pet savedPet = Pet.builder()
                        .petId(p.getPetId())
                        .age(p.getAge())
                        .name(p.getName())
                        .breed(p.getBreed())
                        .type(p.getType())
                        .vaccinationStatus(Pet.Vaccine.PENDING)
                        .adoptionStatus(false)
                        .healthStatus(Pet.Health.NA)
                        .build();

        return petRepository.saveAndFlush(savedPet);
    }

    @Override
    public Pet update(PetDto p) {
        Pet updatedPet = petRepository.findById(p.getPetId()).orElse(null);

        if(updatedPet != null) {
            updatedPet.setHealthStatus(Pet.Health.valueOf(p.getHealthStatus().toUpperCase()));
            updatedPet.setVaccinationStatus(Pet.Vaccine.valueOf(p.getVaccinationStatus().toLowerCase()));
            updatedPet.setAge(p.getAge());
            updatedPet.setLastUpdated(LocalDateTime.now());
            return petRepository.saveAndFlush(updatedPet);
        }

        return null;
    }

    @Override
    public Pet getById(int id) {
        return petRepository.findById(id).orElse(null);
    }

    @Override
    public List<Pet> getAll() {
        return petRepository.findAll();
    }

    @Override
    public PetDto getPetById(int id) {
        return PetDto.from(
            petRepository.findById(id).orElseThrow(() -> new RuntimeException("Pet Not Found!!!"))
        );
    }

    
    

    
}
