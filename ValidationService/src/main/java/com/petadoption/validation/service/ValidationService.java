package com.petadoption.validation.service;

import com.petadoption.validation.dto.ValidationResultDto;

public interface ValidationService {
    ValidationResultDto validatePet(int petId);
    ValidationResultDto validateAdopter(int adopterId);
    ValidationResultDto validateAdoption(int petId, int adopterId);
    ValidationResultDto validateMedical(int petId);
}
