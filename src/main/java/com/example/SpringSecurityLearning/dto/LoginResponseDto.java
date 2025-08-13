package com.example.SpringSecurityLearning.dto;

import lombok.*;

@Data
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class LoginResponseDto {

    private String jwt;

    private Long userId;

}
