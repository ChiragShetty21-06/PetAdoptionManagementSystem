package com.petadoption.validation.service;

import org.apache.el.util.Validation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.petadoption.validation.dto.AdopterDto;
import com.petadoption.validation.dto.ValidationResultDto;
import com.petadoption.validation.feign.AdopterFeignClient;
import com.petadoption.validation.feign.AdoptionFeignClient;
import com.petadoption.validation.feign.MedicalFeignClient;
import com.petadoption.validation.feign.PetFeignClient;

@Service
public class ValidationServiceImpl implements ValidationService{
    
    @Autowired
    private PetFeignClient petFeignClient;

    @Autowired
    private AdopterFeignClient adopterFeignClient;

    @Autowired 
    private MedicalFeignClient medicalFeignClient;

    @Autowired
    private AdoptionFeignClient adoptionFeignClient;

    @Override
    public ValidationResultDto validatePet(int petId) {
        var pet = petFeignClient.getPetById(petId);

        if(pet.getAge() <= 0)
            return ValidationResultDto.fail("Invalid pet age");

        if(pet.getType() == null || pet.getType().isBlank())
            return ValidationResultDto.fail("Pet type missing");
        
        return ValidationResultDto.success();
    }

    @Override
    public ValidationResultDto validateAdopter(int adopterId) {
        AdopterDto adopter = adopterFeignClient.getAdopterById(adopterId);

        if(!adopter.getActiveStatus()) 
            return ValidationResultDto.fail("Adopter profile inactive");

        return ValidationResultDto.success();
    }

    @Override
    public ValidationResultDto validateAdoption(int petId, int adopterId) {
        AdopterDto adopter = adopterFeignClient.getAdopterById(adopterId);
        
        if(adoptionFeignClient.hasReachedLimit(adopter.getAdopterId()))
            return ValidationResultDto.fail("Maximum pets limit reached");
        
        if (adoptionFeignClient.isDuplicateRequest(petId, adopter.getAdopterId()))
            return ValidationResultDto.fail("Duplicate adoption request");
        
        return ValidationResultDto.success();
    }

    @Override
    public ValidationResultDto validateMedical(int petId) {
        if(!medicalFeignClient.isPetVaccinated(petId))
            return ValidationResultDto.fail("Pet vaccination incomplete");
        
        return ValidationResultDto.success();
    }



}
