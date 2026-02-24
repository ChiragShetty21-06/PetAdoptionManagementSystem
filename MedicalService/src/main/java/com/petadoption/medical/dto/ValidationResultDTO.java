package com.petadoption.medical.dto;

import lombok.Data;

@Data
public class ValidationResultDTO {
    private boolean valid;
    private String message;
}
