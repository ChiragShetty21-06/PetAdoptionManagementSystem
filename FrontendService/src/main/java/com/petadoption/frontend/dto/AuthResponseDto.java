package com.petadoption.frontend.dto;

import lombok.Data;

@Data
public class AuthResponseDto {
    private String token;
    private String role;
}
