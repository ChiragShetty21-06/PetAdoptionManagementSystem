package com.petadoption.frontend.client;

import java.util.List;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;

import com.petadoption.frontend.dto.AuthRequestDto;
import com.petadoption.frontend.dto.AuthResponseDto;
import com.petadoption.frontend.dto.RegistrationDto;
import com.petadoption.frontend.dto.UserDto;

@FeignClient(name = "SecurityService")
public interface SecurityClient {
    @PostMapping("/security/login")
    AuthResponseDto login(@RequestBody AuthRequestDto request);

    @PostMapping("/security/register")
    UserDto register(@RequestBody RegistrationDto dto);

    @GetMapping("/security/usersForActivation")
    List<UserDto> usersForActivation();

    @PutMapping("/security/activeUser")
    void activateUser(@RequestBody UserDto user);
}
