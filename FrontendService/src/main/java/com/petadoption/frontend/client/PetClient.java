package com.petadoption.frontend.client;

import java.util.List;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;

import com.petadoption.frontend.dto.PetDto;

@FeignClient(name = "PetService")
public interface PetClient {
    @GetMapping("/pets")
    List<PetDto> getAllPets();

    @GetMapping("/pets/{id}")
    PetDto getPetById(@PathVariable("id") int id);

    @PostMapping("/pets")
    PetDto registerPet(@RequestBody PetDto pet);

    @PutMapping("/pets/{id}")
    PetDto updatePet(@PathVariable("id") int id, @RequestBody PetDto pet);
}
