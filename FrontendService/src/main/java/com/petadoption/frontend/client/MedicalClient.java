package com.petadoption.frontend.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;

import com.petadoption.frontend.dto.MedicalDto;

@FeignClient(name = "MedicalService")
public interface MedicalClient {
    @GetMapping("/medical/pet/{petId}")
    MedicalDto getMedicalRecord(@PathVariable("petId") int petId);

    @GetMapping("/medical/vaccinated/{petId}")
    boolean isPetVaccinated(@PathVariable("petId") int petId);

    @PutMapping("/medical/pet/{petId}")
    MedicalDto updateMedicalRecord(@PathVariable("petId") int petId, @RequestBody MedicalDto dto);
}
