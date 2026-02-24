package com.petadoption.adoption.service;

import java.util.List;

import com.petadoption.adoption.dto.AdoptionRequestDTO;
import com.petadoption.adoption.entity.AdoptionRequest;

public interface AdoptionService {
    AdoptionRequest createRequest(AdoptionRequestDTO dto);
    AdoptionRequest approveRequest(int id);
    AdoptionRequest rejectRequest(int id);
    AdoptionRequest getRequestById(int id);
    List<AdoptionRequest> getAllRequests();
}
