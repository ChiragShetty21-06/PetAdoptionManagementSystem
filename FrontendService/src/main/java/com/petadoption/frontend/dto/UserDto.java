package com.petadoption.frontend.dto;

import lombok.Data;

@Data
public class UserDto {
    private int userId;
    private String username;
    private String role;
    private Boolean active;
}
