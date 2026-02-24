package com.petadoption.pet.dto;

import java.time.LocalDateTime;

import com.petadoption.pet.entity.PetActivity;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class PetActivityDto {
    private int activityId;
    private int petId;
    private String observation;
    private LocalDateTime time;

    public static PetActivityDto from (PetActivity petActivity) {
        return PetActivityDto.builder()
                    .activityId(petActivity.getActivityId())
                    .petId(petActivity.getPet().getPetId())
                    .observation(petActivity.getObservation())
                    .time(petActivity.getTime())
                    .build();
    }
}
