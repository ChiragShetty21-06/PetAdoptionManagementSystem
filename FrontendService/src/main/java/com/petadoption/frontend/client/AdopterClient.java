package com.petadoption.frontend.client;

import java.util.List;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;

import com.petadoption.frontend.dto.AdopterDto;
import com.petadoption.frontend.dto.AdopterRequest;

@FeignClient(name = "AdopterService")
public interface AdopterClient {
    @GetMapping("/adopters")
    List<AdopterDto> getAllAdopters();

    @GetMapping("/adopters/{id}")
    AdopterDto getAdopterById(@PathVariable("id") int id);

    @GetMapping("/adopters/email/{email}")
    AdopterDto getAdopterByEmail(@PathVariable("email") String email);

    @PostMapping("/adopters")
    AdopterDto registerAdopter(@RequestBody AdopterRequest request);

    @PutMapping("/adopters/{id}")
    AdopterDto updateAdopter(@PathVariable("id") int id, @RequestBody AdopterRequest request);
}
