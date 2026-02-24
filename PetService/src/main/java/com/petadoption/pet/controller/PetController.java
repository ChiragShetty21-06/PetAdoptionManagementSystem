package com.petadoption.pet.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.petadoption.pet.dto.PetDto;
import com.petadoption.pet.entity.Pet;
import com.petadoption.pet.feign.SecurityFeignClient;
import com.petadoption.pet.service.PetService;

@RestController
@RequestMapping("/pets")
public class PetController {
    
    @Autowired
    private PetService petService;

    @Autowired
    private SecurityFeignClient securityFeignClient;

    @GetMapping("/{id}")
    public PetDto getPetById(@PathVariable int id) {
        return petService.getPetById(id);
    }

    @PostMapping
    public PetDto registerPet(@RequestBody PetDto pet, @RequestHeader("Authorization") String token) {
        if(!securityFeignClient.authorize(token, "ADMIN") && !securityFeignClient.authorize(token, "STAFF") && !securityFeignClient.authorize(token, "VOLUNTEER"))
            throw new RuntimeException("Access Denied");
        
        Pet p = petService.save(pet);
        return PetDto.from(p);
    }

    @PutMapping("/{id}")
    public PetDto updatePet(@PathVariable int id, @RequestBody PetDto pet, @RequestHeader("Authorization") String token) {
        if(!securityFeignClient.authorize(token, "ADMIN") && !securityFeignClient.authorize(token, "STAFF") && !securityFeignClient.authorize(token, "VOLUNTEER"))
            throw new RuntimeException("Access Denied");
        
        pet.setPetId(id);
        Pet p = petService.save(pet);
        return PetDto.from(p);
    }

    @GetMapping
    public List<PetDto> getAllPets() {
        return petService.getAll().stream().map(PetDto::from).toList();
    }

}
