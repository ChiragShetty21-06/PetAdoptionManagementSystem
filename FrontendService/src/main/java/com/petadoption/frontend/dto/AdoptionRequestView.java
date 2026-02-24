package com.petadoption.frontend.dto;

import lombok.Data;

@Data
public class AdoptionRequestView {
    private int requestId;
    private int adopterId;
    private int petId;
    private String status;
    private String requestDate;
}
