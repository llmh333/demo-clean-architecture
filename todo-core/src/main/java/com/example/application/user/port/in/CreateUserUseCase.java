package com.example.application.user.port.in;

import com.example.application.user.port.in.command.CreateUserCommand;
import com.example.domain.model.User;
public interface CreateUserUseCase {
    User execute(CreateUserCommand command);
}
