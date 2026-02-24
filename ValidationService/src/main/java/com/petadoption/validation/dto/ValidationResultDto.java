package com.petadoption.validation.dto;

import org.apache.el.util.Validation;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class ValidationResultDto {
    private boolean valid;
    private String message;

    public static ValidationResultDto success() {
        return ValidationResultDto.builder()
                .valid(true)
                .message("Validation Successful")
                .build();
    }

    public static ValidationResultDto fail(String msg) {
        return ValidationResultDto.builder()
                .valid(false)
                .message(msg)
                .build();
    }
}
