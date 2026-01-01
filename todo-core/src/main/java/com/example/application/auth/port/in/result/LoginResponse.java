package com.example.application.auth.port.in.result;

import lombok.Data;

public record LoginResponse(String type, String accessToken, String refreshToken) {

    public LoginResponse(String accessToken, String refreshToken) {
        this("Bearer", accessToken, refreshToken);
    }
}
