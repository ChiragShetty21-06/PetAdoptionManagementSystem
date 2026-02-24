package com.petadoption.security.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.petadoption.security.dto.AuthRequestDto;
import com.petadoption.security.dto.AuthResponseDto;
import com.petadoption.security.dto.RegistrationDto;
import com.petadoption.security.dto.UserDto;
import com.petadoption.security.service.SecurityFunctions;

@RestController
@RequestMapping("/security")
public class SecurityController {
    
    @Autowired
    private SecurityFunctions securityServices;

    @PostMapping("/login")
    public AuthResponseDto login(@RequestBody AuthRequestDto requestDto) {
        return securityServices.authenticate(requestDto);
    }

    @PostMapping("/register")
    public UserDto register(@RequestBody RegistrationDto registrationDto) {
        return securityServices.registerUser(registrationDto);
    }

    @GetMapping("/authorize")
    public boolean authorize(@RequestHeader("Authorization") String token, @RequestHeader("Role") String role) {
        return securityServices.authorize(token, role);
    }

    @PutMapping("/activeUser")
    public void activate(@RequestBody UserDto userDto) {
        securityServices.approveNewUser(userDto);
        return;
    }

    @GetMapping("/usersForActivation")
    public List<UserDto> forActivation() {
        return securityServices.getUsersForActivation();
    }

}
