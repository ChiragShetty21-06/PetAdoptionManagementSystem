package com.petadoption.pet.service;

import java.util.List;

import com.petadoption.pet.dto.PetDto;
import com.petadoption.pet.entity.Pet;

public interface PetService {
    public Pet save(PetDto p);
    public Pet update(PetDto p);
    public Pet getById(int id);
    public List<Pet> getAll();
    PetDto getPetById(int id);
}
