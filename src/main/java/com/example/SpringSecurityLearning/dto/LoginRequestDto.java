package com.example.SpringSecurityLearning.dto;

import lombok.Data;

@Data
public class LoginRequestDto {

    private String username;
    private String password;
}
