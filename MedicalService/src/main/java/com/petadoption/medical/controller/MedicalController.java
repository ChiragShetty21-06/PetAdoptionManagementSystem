package com.petadoption.medical.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.petadoption.medical.dto.MedicalDTO;
import com.petadoption.medical.entity.MedicalRecord;
import com.petadoption.medical.sevice.MedicalFunctions;

@RestController
@RequestMapping("/medical")
public class MedicalController {
    
    @Autowired
    private MedicalFunctions medicalFunctions;

    @GetMapping("/pet/{petId}")
    public MedicalDTO getMedicalRecord(@PathVariable int petId) {
        MedicalDTO medicalDTO = medicalFunctions.getRecordByPetId(petId);

        if(medicalDTO==null){
            medicalDTO = MedicalDTO.builder()
                    .petId(petId)
                    .vaccinationStatus(MedicalRecord.VaccinationStatus.PENDING.toString())
                    .healthCondition("NA")
                    .build();
        }
        return medicalDTO;
    }

    @GetMapping("/vaccinated/{petId}")
    public boolean isPetVaccinated(@PathVariable int petId){
        return medicalFunctions.isPetVaccinated(petId);
    }

    @PutMapping("/pet/{petId}")
    MedicalDTO updateMedicalRecord(@PathVariable int petId,
                                   @RequestBody MedicalDTO dto){
        return medicalFunctions.updateRecord(petId,dto);
    }
    
}
