package com.petadoption.validation.feign;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.petadoption.validation.dto.PetDto;

@FeignClient(name = "PetService")
public interface PetFeignClient {
    @GetMapping("/pets/{id}")
    PetDto getPetById(@PathVariable int id);
}
