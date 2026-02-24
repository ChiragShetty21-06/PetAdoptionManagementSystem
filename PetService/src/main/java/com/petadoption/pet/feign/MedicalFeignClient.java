package com.petadoption.pet.feign;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.petadoption.pet.dto.MedicalDto;

@FeignClient(name = "MedicalService")
public interface MedicalFeignClient {

    @GetMapping("/medical/pet/{petId}")
    MedicalDto getMedicalRecord(@PathVariable int petId);

    @GetMapping("/medical/vaccinated/{petId}")
    boolean isPetVaccinated(@PathVariable int petId);
    
}
