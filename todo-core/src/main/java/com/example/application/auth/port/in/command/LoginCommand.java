package com.example.application.auth.port.in.command;

import lombok.Data;

@Data
public class LoginCommand {
    private String username;
    private String password;
}
