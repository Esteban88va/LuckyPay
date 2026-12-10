package com.example.luckypay.dtos;

import java.util.List;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class loginResquestDtoResponse {

    private Long id;
    private String user;
    private String nombreCompleto;
    private List<String> roles;
    private String token;
}