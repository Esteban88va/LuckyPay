package com.example.luckypay.controllers;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.luckypay.dtos.loginRequestDto;
import com.example.luckypay.dtos.loginResquestDtoResponse;
import com.example.luckypay.services.AuthService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthService authService;

    // POST /auth/login  { "username": "...", "password": "..." }
    @PostMapping("/login")
    public ResponseEntity<loginResquestDtoResponse> login(@Valid @RequestBody loginRequestDto request) {
        return ResponseEntity.ok(authService.login(request));
    }
}
