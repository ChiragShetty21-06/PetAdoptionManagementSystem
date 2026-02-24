package com.petadoption.validation.feign;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "MedicalService")
public interface MedicalFeignClient {
    
    @GetMapping("/medical/vaccinated/{petId}")
    boolean isPetVaccinated(@PathVariable int petId);

}
