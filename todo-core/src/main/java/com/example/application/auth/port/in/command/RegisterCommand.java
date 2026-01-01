package com.example.application.auth.port.in.command;

import lombok.Data;

@Data
public class RegisterCommand {
    private String username;
    private String password;
    private String email;
    private String firstName;
    private String lastName;
}
