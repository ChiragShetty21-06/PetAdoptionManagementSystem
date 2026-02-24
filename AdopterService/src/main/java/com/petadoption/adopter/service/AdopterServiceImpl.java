package com.petadoption.adopter.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.petadoption.adopter.dto.AdopterRequest;
import com.petadoption.adopter.entity.Adopter;
import com.petadoption.adopter.repository.AdopterRepository;

@Service
public class AdopterServiceImpl implements AdopterService {

    private final AdopterRepository adopterRepository;

    public AdopterServiceImpl(AdopterRepository adopterRepository) {
        this.adopterRepository = adopterRepository;
    }

    @Override
    public Adopter registerAdopter(AdopterRequest adopter) {
        Adopter a = new Adopter();
        a.setName(adopter.getName());
        a.setAddress(adopter.getAddress());
        a.setEmail(adopter.getEmail());
        a.setPhone(adopter.getPhone());
        a.setPreference(adopter.getPreference());
        a.setActive(true);

        return adopterRepository.save(a);
    }

    @Override
    public Adopter updateAdopter(int id, AdopterRequest adopter) {
        Adopter a = adopterRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("Adopter not found"));
        
        a.setName(adopter.getName());
        a.setAddress(adopter.getAddress());
        a.setEmail(adopter.getEmail());
        a.setPhone(adopter.getPhone());
        a.setPreference(adopter.getPreference());
        
        return adopterRepository.save(a);
    }

    @Override
    public Adopter deactivateAdopter(int id) {
        Adopter adopter = adopterRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("Adopter not found"));
        
        adopter.setActive(false);
        return adopterRepository.save(adopter);
    }

    @Override
    public List<Adopter> getAllAdopters() {
        return adopterRepository.findAll();
    }

    @Override
    public Adopter getAdopterById(int id) {
        return adopterRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("Adopter not found"));
    }

    @Override
    public void deleteAdopter(int id) {
        Adopter adopter = adopterRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("Adopter not found"));

        adopterRepository.delete(adopter);
    }

    @Override
    public Adopter getAdopterByEmail(String email) {
        return adopterRepository.findByEmail(email)
                                .orElseThrow(() -> new RuntimeException("Adopter not found with email: " + email));
    }
    
}
