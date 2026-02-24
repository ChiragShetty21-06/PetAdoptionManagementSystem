package com.petadoption.medical.feign;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.petadoption.medical.dto.ValidationResultDTO;

@FeignClient(name = "ValidationService")
public interface ValidationFeignClient {
    
    @GetMapping("/validation/medical")
    ValidationResultDTO validateMedical(@RequestParam int petId);

}
