package com.petadoption.validation.dto;

import lombok.Data;

@Data
public class AdopterDto {
    
    private int adopterId;
    private String contact;
    private Boolean activeStatus;

}
