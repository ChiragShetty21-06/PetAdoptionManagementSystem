package com.petadoption.adopter.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.petadoption.adopter.dto.AdopterRequest;
import com.petadoption.adopter.entity.Adopter;
import com.petadoption.adopter.service.AdopterService;

@RestController
@RequestMapping("/adopters")
public class AdopterController {
    
    private final AdopterService adopterService;

    public AdopterController(AdopterService adopterService) {
        this.adopterService = adopterService;
    }

    @PostMapping
    public ResponseEntity<Adopter> registerAdopter(@RequestBody AdopterRequest request) {
        return ResponseEntity.ok(adopterService.registerAdopter(request));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Adopter> updateAdopter(@PathVariable int id, @RequestBody AdopterRequest request) {
        return ResponseEntity.ok(adopterService.updateAdopter(id, request));
    }

    @PutMapping("/{id}/deactivate")
    public ResponseEntity<Adopter> deactivateAdopter(@PathVariable int id) {
        return ResponseEntity.ok(adopterService.deactivateAdopter(id));
    }

    @GetMapping
    public ResponseEntity<List<Adopter>> getAllAdopters() {
        return ResponseEntity.ok(adopterService.getAllAdopters());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Adopter> getAdopterById(@PathVariable int id) {
        return ResponseEntity.ok(adopterService.getAdopterById(id));
    }

    @GetMapping("/email/{email}")
    public ResponseEntity<Adopter> getAdopterByEmail(@PathVariable String email) {
        return ResponseEntity.ok(adopterService.getAdopterByEmail(email));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteAdopter(@PathVariable int id) {
        adopterService.deleteAdopter(id);
        return ResponseEntity.ok("Adopter deleted successfully");
    }


}
