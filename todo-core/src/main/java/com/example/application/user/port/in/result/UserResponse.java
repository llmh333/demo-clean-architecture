package com.example.application.user.port.in.result;

import com.example.domain.model.User;
import lombok.Data;

public record UserResponse(String id, String username, String email, String firstName, String lastName) {

    public static UserResponse fromDomain(User user) {
        return new UserResponse(
                user.getId(),
                user.getUsername(),
                user.getEmail(),
                user.getFirstName(),
                user.getLastName()
        );
    }
}
