package com.example.application.user.port.in.command;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;

public record CreateUserCommand(
    @Pattern(regexp = "^[a-zA-Z0-9]{6,}$", message = "Username must be at least 6 chars")
    @NotNull
    String username,

    @Pattern(regexp = "^(?=.*[A-Z])(?=.*[^a-zA-Z0-9]).{8,}$")
    @NotNull
    String password,

    @Email
    @NotNull
    String email,

    @Pattern(regexp = "^[a-zA-Z]+$")
    @NotNull
    String firstName,

    @Pattern(regexp = "^[a-zA-Z]+$")
    @NotNull
    String lastName
) {
}
