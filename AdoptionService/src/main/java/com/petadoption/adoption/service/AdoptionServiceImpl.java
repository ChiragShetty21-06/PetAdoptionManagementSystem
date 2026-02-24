package com.petadoption.adoption.service;

import java.time.LocalDate;
import java.util.List;

import org.springframework.stereotype.Service;

import com.petadoption.adoption.dto.AdoptionRequestDTO;
import com.petadoption.adoption.entity.AdoptionRequest;
import com.petadoption.adoption.entity.AdoptionStatus;
import com.petadoption.adoption.repository.AdoptionRepository;

@Service
public class AdoptionServiceImpl implements AdoptionService {

    private final AdoptionRepository adoptionRepository;

    public AdoptionServiceImpl(AdoptionRepository adoptionRepository) {
        this.adoptionRepository = adoptionRepository;
    }

    @Override
    public AdoptionRequest createRequest(AdoptionRequestDTO dto) {

        // TODO: Call AdopterService & PetService & ValidationService here

        AdoptionRequest request = new AdoptionRequest();
        request.setAdopterId(dto.getAdopterId());
        request.setPetId(dto.getPetId());
        request.setRequestDate(LocalDate.now());
        request.setStatus(AdoptionStatus.PENDING);

        return adoptionRepository.save(request);
    }

    @Override
    public AdoptionRequest approveRequest(int id) {
        AdoptionRequest request = getRequestById(id);

        // TODO: Validate pet vaccination via MedicalService
        // TODO: Update pet adoption status via PetService

        request.setStatus(AdoptionStatus.APPROVED);
        return adoptionRepository.save(request);
    }

    @Override
    public AdoptionRequest rejectRequest(int id) {
        AdoptionRequest request = getRequestById(id);
        request.setStatus(AdoptionStatus.REJECTED);
        return adoptionRepository.save(request);
    }

    @Override
    public AdoptionRequest getRequestById(int id) {
        return adoptionRepository.findById(id)
                                 .orElseThrow(() -> new RuntimeException("Adoption request not found"));
    }

    @Override
    public List<AdoptionRequest> getAllRequests() {
        return adoptionRepository.findAll();
    }
}
