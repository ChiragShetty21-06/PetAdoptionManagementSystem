package com.petadoption.validation.feign;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "AdoptionService")
public interface AdoptionFeignClient {
    @GetMapping("/adoption/limit/{adopterId}")
    boolean hasReachedLimit(@PathVariable int adopterId);

    @GetMapping("/adoption/duplicate/{petId}/{adopterId}")
    boolean isDuplicateRequest(@PathVariable int petId, @PathVariable int adopterId);
}
