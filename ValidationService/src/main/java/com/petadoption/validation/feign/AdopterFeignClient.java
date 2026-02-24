package com.petadoption.validation.feign;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;

import com.petadoption.validation.dto.AdopterDto;

@FeignClient(name = "AdopterService")
public interface AdopterFeignClient {
    
    @GetMapping("/adopters/{id}")
    AdopterDto getAdopterById(@PathVariable int id);

    @GetMapping("/adopters/check-duplicate")
    boolean isContactDuplicate(@RequestParam String contact);

    @GetMapping("/adopters/contact/{contact}")
    public AdopterDto getAdopterByContact(@PathVariable String contact);

}
