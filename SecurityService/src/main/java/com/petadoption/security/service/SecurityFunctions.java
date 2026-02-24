package com.petadoption.security.service;

import java.util.List;

import com.petadoption.security.dto.AuthRequestDto;
import com.petadoption.security.dto.AuthResponseDto;
import com.petadoption.security.dto.RegistrationDto;
import com.petadoption.security.dto.UserDto;

public interface SecurityFunctions {
    
    AuthResponseDto authenticate(AuthRequestDto request);
    boolean authorize(String token, String role);
    UserDto registerUser(RegistrationDto dto);
    void approveNewUser(UserDto user);
    List<UserDto> getUsersForActivation();

}
