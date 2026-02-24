package com.petadoption.adopter.service;

import java.util.List;

import com.petadoption.adopter.dto.AdopterRequest;
import com.petadoption.adopter.entity.Adopter;

public interface AdopterService {
    Adopter registerAdopter(AdopterRequest adopter);
    Adopter updateAdopter(int id, AdopterRequest adopter);
    Adopter deactivateAdopter(int id);
    List<Adopter> getAllAdopters();
    Adopter getAdopterById(int id);
    Adopter getAdopterByEmail(String email);
    void deleteAdopter(int id);
}
