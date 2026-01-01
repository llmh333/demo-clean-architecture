package com.example.application.auth.service;

import com.example.application.auth.port.in.AuthUseCase;
import com.example.application.auth.port.in.command.LoginCommand;
import com.example.application.auth.port.in.command.RegisterCommand;
import com.example.application.auth.port.in.result.LoginResponse;
import com.example.application.auth.port.out.PasswordEncoderPort;
import com.example.application.auth.port.out.TokenProviderPort;
import com.example.application.user.port.in.result.UserResponse;
import com.example.application.user.port.out.UserRepository;
import com.example.domain.constant.annotation.UseCase;
import com.example.domain.exception.BadRequestException;
import com.example.domain.exception.ResourceNotFoundException;
import com.example.domain.exception.ResourcesAlreadyExistsException;
import com.example.domain.model.User;
import lombok.RequiredArgsConstructor;

import java.util.Optional;

@RequiredArgsConstructor
@UseCase
public class AuthService implements AuthUseCase {

    private final UserRepository userRepository;
    private final TokenProviderPort tokenProviderPort;
    private final PasswordEncoderPort passwordEncoderPort;
    @Override
    public LoginResponse login(LoginCommand command) {
        Optional<User> userOptional = userRepository.findByUsername(command.getUsername());
        if (userOptional.isEmpty()) {
            throw new ResourceNotFoundException();
        }

        User user = userOptional.get();
        if (!passwordEncoderPort.matches(command.getPassword(), user.getPassword())) {
            throw new BadRequestException();
        }

        String accessToken = tokenProviderPort.generateToken(user, true);
        String refreshToken = tokenProviderPort.generateToken(user, false);

        return new LoginResponse(accessToken, refreshToken);
    }

    @Override
    public UserResponse register(RegisterCommand command) {
        if (userRepository.existsByUsername(command.getUsername())) {
            throw new ResourcesAlreadyExistsException();
        }
        if (userRepository.existsByEmail(command.getEmail())) {
            throw new ResourcesAlreadyExistsException();
        }

        User newUser = User.builder()
                .username(command.getUsername())
                .password(passwordEncoderPort.encode(command.getPassword()))
                .firstName(command.getFirstName())
                .lastName(command.getLastName())
                .email(command.getEmail())
                .build();
        User userResponse = userRepository.save(newUser);
        return UserResponse.fromDomain(userResponse);
    }
}