package com.petadoption.frontend.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.petadoption.frontend.dto.ValidationResultDto;

@FeignClient(name = "ValidationService")
public interface ValidationClient {
    @GetMapping("/validation/pet")
    ValidationResultDto validatePet(@RequestParam("petId") int petId);

    @GetMapping("/validation/adopter")
    ValidationResultDto validateAdopter(@RequestParam("adopterId") int adopterId);

    @GetMapping("/validation/adoption")
    ValidationResultDto validateAdoption(@RequestParam("petId") int petId, @RequestParam("adopterId") int adopterId);

    @GetMapping("/validation/medical")
    ValidationResultDto validateMedical(@RequestParam("petId") int petId);
}
