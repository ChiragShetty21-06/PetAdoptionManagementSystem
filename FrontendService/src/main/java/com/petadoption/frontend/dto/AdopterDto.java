package com.petadoption.frontend.dto;

import lombok.Data;

@Data
public class AdopterDto {
    private int adopterId;
    private String name;
    private String address;
    private String email;
    private String phone;
    private String preference;
    private Boolean active;
}
