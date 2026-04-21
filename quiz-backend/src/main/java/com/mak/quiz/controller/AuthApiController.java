package com.mak.quiz.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.mak.quiz.dto.auth.AuthResponse;
import com.mak.quiz.dto.auth.LoginRequest;
import com.mak.quiz.dto.auth.RegisterRequest;
import com.mak.quiz.service.AuthService;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;


@RestController
@RequestMapping("api/auth")
@RequiredArgsConstructor
public class AuthApiController {
    
    private final AuthService authService;

    @PostMapping("register")
    public AuthResponse register(@RequestBody RegisterRequest request) {       
        return authService.register(request);
    }

    @PostMapping("login")
    public AuthResponse login(@RequestBody LoginRequest request) {
        return authService.login(request);
    }
    
}
