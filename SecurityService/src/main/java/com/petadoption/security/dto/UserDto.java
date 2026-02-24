package com.petadoption.security.dto;

import com.petadoption.security.entity.UserAccount;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class UserDto {
    
    private int userId;
    private String username;
    private String role;
    private Boolean active;

    public static UserDto from(UserAccount userAccount) {
        return UserDto.builder()
                .userId(userAccount.getUserId())
                .username(userAccount.getUsername())
                .role(userAccount.getRole().name())
                .active(userAccount.getActive())
                .build();
    }

}
