package com.petadoption.adoption.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.petadoption.adoption.dto.AdoptionRequestDTO;
import com.petadoption.adoption.entity.AdoptionRequest;
import com.petadoption.adoption.service.AdoptionService;

@RestController
@RequestMapping("/adoptions")
public class AdoptionController {
    
    private final AdoptionService adoptionService;

    public AdoptionController(AdoptionService adoptionService) {
        this.adoptionService = adoptionService;
    }

    @PostMapping
    public ResponseEntity<AdoptionRequest> createRequest(@RequestBody AdoptionRequestDTO dto) {
        return ResponseEntity.ok(adoptionService.createRequest(dto));
    }

    @PutMapping("/{id}/approve")
    public ResponseEntity<AdoptionRequest> approve(@PathVariable int id) {
        return ResponseEntity.ok(adoptionService.approveRequest(id));
    }

    @PutMapping("/{id}/reject")
    public ResponseEntity<AdoptionRequest> reject(@PathVariable int id) {
        return ResponseEntity.ok(adoptionService.rejectRequest(id));
    }

    @GetMapping("/{id}")
    public ResponseEntity<AdoptionRequest> getById(@PathVariable int id) {
        return ResponseEntity.ok(adoptionService.getRequestById(id));
    }

    @GetMapping
    public ResponseEntity<List<AdoptionRequest>> getAll() {
        return ResponseEntity.ok(adoptionService.getAllRequests());
    }
}
