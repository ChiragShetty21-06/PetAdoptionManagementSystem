package com.petadoption.frontend.dto;

import lombok.Data;

@Data
public class AdopterRequest {
    private String name;
    private String address;
    private String email;
    private String phone;
    private String preference;
}
