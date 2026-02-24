package com.petadoption.medical.sevice;

import java.util.List;

import com.petadoption.medical.dto.MedicalDTO;

public interface MedicalFunctions {
    
    MedicalDTO addRecord(MedicalDTO dto);
    MedicalDTO updateRecord(int recordId, MedicalDTO dto);
    MedicalDTO getRecordByPetId(int petId);
    List<MedicalDTO> getAllRecords();
    boolean isPetVaccinated(int petId);
}
