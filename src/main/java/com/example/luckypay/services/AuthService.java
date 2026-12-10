package com.example.luckypay.services;

import com.example.luckypay.dtos.loginRequestDto;
import com.example.luckypay.dtos.loginResquestDtoResponse;

public interface AuthService {

    loginResquestDtoResponse login(loginRequestDto request);
}