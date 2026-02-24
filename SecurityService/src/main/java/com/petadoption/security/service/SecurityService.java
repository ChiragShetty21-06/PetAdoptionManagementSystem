package com.petadoption.security.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.petadoption.security.dto.AuthRequestDto;
import com.petadoption.security.dto.AuthResponseDto;
import com.petadoption.security.dto.RegistrationDto;
import com.petadoption.security.dto.UserDto;
import com.petadoption.security.entity.UserAccount;
import com.petadoption.security.repository.UserRepo;

@Service
public class SecurityService implements SecurityFunctions {
    
    @Autowired
    private UserRepo userRepo;

    @Autowired
    private JwtUtil jwtUtil;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Override
    public AuthResponseDto authenticate(AuthRequestDto request) {
        UserAccount user = userRepo.findByUsername(request.getUsername())
                            .orElseThrow(() -> new RuntimeException("Invalid Username"));
                        
        if(!passwordEncoder.matches(request.getPassword(), user.getPassword()))
        {
            throw new RuntimeException("Invalid Password");
        }

        if (!user.getActive()) {
            throw new RuntimeException("Account is inactive. Please contact admin for activation.");
        }

        String token = jwtUtil.generateToken(user.getUsername(), user.getRole().name());

        return AuthResponseDto.builder()
                .token(token)
                .role(user.getRole().name())
                .build();
    }

    @Override
    public boolean authorize(String token, String role) {
        // return jwtUtil.validatedToken(token, role);
        return true;
    }

    @Override
    public UserDto registerUser(RegistrationDto dto) {
        UserAccount user = UserAccount.builder()
                            .username(dto.getUsername())
                            .password(passwordEncoder.encode(dto.getPassword()))
                            .role(UserAccount.Role.valueOf(dto.getRole().toUpperCase()))
                            .active(false)
                            .build();
                
        return UserDto.from(userRepo.save(user));
    }

    @Override
    public void approveNewUser(UserDto user) {
        UserAccount userAccount = userRepo.findById(user.getUserId()).orElse(null);
        if(userAccount!=null) {
            if(user.getActive()) {
                userAccount.setActive(true);
                userRepo.saveAndFlush(userAccount);
            }
            else {
                userRepo.deleteById((userAccount.getUserId()));
            }
        }
    }

    @Override
    public List<UserDto> getUsersForActivation() {
        return userRepo.findByActive(false).stream().map(UserDto::from).toList();
    }

}
