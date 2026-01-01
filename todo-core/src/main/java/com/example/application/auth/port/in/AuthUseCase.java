package com.example.application.auth.port.in;

import com.example.application.auth.port.in.command.LoginCommand;
import com.example.application.auth.port.in.command.RegisterCommand;
import com.example.application.auth.port.in.result.LoginResponse;
import com.example.application.user.port.in.result.UserResponse;
import com.example.domain.constant.annotation.UseCase;

public interface AuthUseCase {
    LoginResponse login(LoginCommand command);

    UserResponse register(RegisterCommand command);
}
