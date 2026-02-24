package com.petadoption.frontend.client;

import java.util.List;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;

import com.petadoption.frontend.dto.AdoptionRequestDto;
import com.petadoption.frontend.dto.AdoptionRequestView;

@FeignClient(name = "AdoptionService")
public interface AdoptionClient {
    @GetMapping("/adoptions")
    List<AdoptionRequestView> getAllRequests();

    @GetMapping("/adoptions/{id}")
    AdoptionRequestView getById(@PathVariable("id") int id);

    @PostMapping("/adoptions")
    AdoptionRequestView createRequest(@RequestBody AdoptionRequestDto dto);

    @PutMapping("/adoptions/{id}/approve")
    AdoptionRequestView approve(@PathVariable("id") int id);

    @PutMapping("/adoptions/{id}/reject")
    AdoptionRequestView reject(@PathVariable("id") int id);
}
