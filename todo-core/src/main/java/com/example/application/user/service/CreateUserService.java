package com.example.application.user.service;

import com.example.application.auth.port.out.PasswordEncoderPort;
import com.example.application.user.port.in.command.CreateUserCommand;
import com.example.application.user.port.in.CreateUserUseCase;
import com.example.application.user.port.out.UserRepository;
import com.example.domain.constant.annotation.UseCase;
import com.example.domain.exception.ResourcesAlreadyExistsException;
import com.example.domain.model.User;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
@UseCase
public class CreateUserService implements CreateUserUseCase {
    private final UserRepository userRepository;
    private final PasswordEncoderPort passwordEncoderPort;

    @Override
    public User execute(CreateUserCommand command) {
        if (userRepository.existsByUsername(command.username())) {
            throw new ResourcesAlreadyExistsException();
        }
        if (userRepository.existsByEmail(command.email())) {
            throw new ResourcesAlreadyExistsException();
        }

        User user = User.builder()
                .username(command.username())
                .password(passwordEncoderPort.encode(command.password()))
                .firstName(command.firstName())
                .lastName(command.lastName())
                .email(command.email())
                .build();

        return userRepository.save(user);
    }
}
