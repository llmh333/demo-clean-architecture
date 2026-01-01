package com.example.dto.response;

public record LoginResponseDto(
        String type,
        String accessToken,
        String refreshToken
) {
}
