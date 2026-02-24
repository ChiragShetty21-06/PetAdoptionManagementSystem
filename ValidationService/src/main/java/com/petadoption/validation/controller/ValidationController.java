package com.petadoption.validation.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.petadoption.validation.dto.ValidationResultDto;
import com.petadoption.validation.service.ValidationService;

@RestController
@RequestMapping("/validation")
public class ValidationController {
    
    @Autowired
    private ValidationService validationService;

    @GetMapping("/pet")
    public ValidationResultDto validatePet(@RequestParam int petId) {
        return validationService.validatePet(petId);
    }

    @GetMapping("/adopter")
    public ValidationResultDto validateAdopter(@RequestParam int adopterId) {
        return validationService.validateAdopter(adopterId);
    }

    @GetMapping("/adoption")
    public ValidationResultDto validateAdoption(@RequestParam int petId, @RequestParam int adopterId) {
        return validationService.validateAdoption(petId, adopterId);
    } 

    @GetMapping("/medical")
    public ValidationResultDto validateMedical(@RequestParam int petId) {
        return validationService.validateMedical(petId);
    }
}
