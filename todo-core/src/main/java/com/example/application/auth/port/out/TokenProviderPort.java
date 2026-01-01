package com.example.application.auth.port.out;

import com.example.domain.model.User;

public interface TokenProviderPort {
    String generateToken(User user, boolean isAccessToken);
}
