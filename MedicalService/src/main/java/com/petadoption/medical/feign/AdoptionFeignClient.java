package com.petadoption.medical.feign;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "AdoptionService")
public interface AdoptionFeignClient {
    
    @GetMapping("/adoption/approved/pet/{petId}")
    boolean isPetAdopted(@PathVariable int petId);
}
