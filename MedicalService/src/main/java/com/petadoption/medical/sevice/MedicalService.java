package com.petadoption.medical.sevice;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.petadoption.medical.dto.MedicalDTO;
import com.petadoption.medical.entity.MedicalRecord;
import com.petadoption.medical.repository.MedicalRecordRepository;

@Service
public class MedicalService implements MedicalFunctions {
    
    @Autowired
    private MedicalRecordRepository medicalRecordRepository;

    @Override
    public MedicalDTO addRecord(MedicalDTO dto) {

        MedicalRecord record = MedicalRecord.builder()
            .petId(dto.getPetId())
            .healthCondition(MedicalRecord.Health.valueOf(dto.getHealthCondition().toUpperCase()))
            .vaccinationStatus(MedicalRecord.VaccinationStatus.valueOf(dto.getVaccinationStatus().toUpperCase()))
            .treatmentDetails(dto.getTreatmentDetails())
            .lastCheckupDate(LocalDateTime.now())
            .build();

        return MedicalDTO.from(medicalRecordRepository.save(record));
    }

    @Override
    public MedicalDTO updateRecord(int petId, MedicalDTO dto) {

        MedicalRecord record = medicalRecordRepository.findByPetId(petId).orElse(null);
        if(record == null) {
            return addRecord(dto);
        }
        record.setHealthCondition(MedicalRecord.Health.valueOf(dto.getHealthCondition().toUpperCase()));
        record.setVaccinationStatus(MedicalRecord.VaccinationStatus.valueOf(dto.getVaccinationStatus().toUpperCase()));
        record.setTreatmentDetails(dto.getTreatmentDetails());
        record.setLastCheckupDate(LocalDateTime.now());

        return MedicalDTO.from(medicalRecordRepository.save(record));
    }

    @Override
    public MedicalDTO getRecordByPetId(int petId) {
        MedicalRecord medicalRecord = medicalRecordRepository.findByPetId(petId).orElse(null);
        if(medicalRecord == null) {
            return null;
        }

        return MedicalDTO.from(medicalRecord);
    }

    @Override
    public List<MedicalDTO> getAllRecords() {
        return medicalRecordRepository.findAll().stream()
                .map(MedicalDTO::from)
                .toList();
    }

    @Override
    public boolean isPetVaccinated(int petId) {
        MedicalRecord medicalRecord = medicalRecordRepository.findByPetId(petId).orElse(null);
        if(medicalRecord == null) {
            return false;
        }
        return medicalRecord.getVaccinationStatus() == MedicalRecord.VaccinationStatus.COMPLETE;
    }



}
