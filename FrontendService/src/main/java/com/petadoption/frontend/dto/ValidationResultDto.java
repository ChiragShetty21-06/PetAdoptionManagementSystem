package com.petadoption.frontend.dto;

import lombok.Data;

@Data
public class ValidationResultDto {
    private boolean valid;
    private String message;
}
