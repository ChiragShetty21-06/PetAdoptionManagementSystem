package com.petadoption.pet.dto;

import com.petadoption.pet.entity.PetImage;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class PetImageDto {
    private int imgId;
    private int petId;
    private String imgUrl;

    public static PetImageDto from (PetImage p) {
        return PetImageDto.builder()
                .imgId(p.getImgId())
                .petId(p.getPet().getPetId())
                .imgUrl(p.getImgUrl())
                .build();
    }
}
