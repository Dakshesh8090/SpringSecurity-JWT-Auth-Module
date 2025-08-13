package com.example.SpringSecurityLearning.security;

import com.example.SpringSecurityLearning.dto.LoginRequestDto;
import com.example.SpringSecurityLearning.dto.LoginResponseDto;
import com.example.SpringSecurityLearning.dto.SignupResponseDto;
import com.example.SpringSecurityLearning.entity.User;
import com.example.SpringSecurityLearning.repository.StudentRepository;
import com.example.SpringSecurityLearning.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final AuthUtil authUtil;
    private final AuthenticationManager authenticationManager;
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public LoginResponseDto login(LoginRequestDto loginRequestDto) {
        Authentication authentication = authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(loginRequestDto.getUsername(), loginRequestDto.getPassword()));

        User user = (User) authentication.getPrincipal();

        String token = authUtil.generateAccessToken(user);

        return new LoginResponseDto(token, user.getId());
    }

    public SignupResponseDto signup(LoginRequestDto signupRequestDto) {
        User user = userRepository.findByUsername(signupRequestDto.getUsername()).orElse(null);

        //if user exists
        if(user!=null){
            throw new IllegalArgumentException("User Already Exists !");
        }

        //if not then
        user = userRepository.save(User.builder()

                .username(signupRequestDto.getUsername())

                .password(passwordEncoder.encode(signupRequestDto.getPassword()))
                .build()
        );

        return new SignupResponseDto(user.getId(), user.getUsername());
    }
}
