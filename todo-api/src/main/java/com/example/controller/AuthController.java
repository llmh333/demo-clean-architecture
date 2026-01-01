package com.example.controller;


import com.example.application.auth.port.in.AuthUseCase;
import com.example.application.auth.port.in.command.LoginCommand;
import com.example.application.auth.port.in.command.RegisterCommand;
import com.example.application.auth.port.in.result.LoginResponse;
import com.example.application.auth.service.AuthService;
import com.example.application.user.port.in.command.CreateUserCommand;
import com.example.application.user.port.in.CreateUserUseCase;
import com.example.application.user.port.in.result.UserResponse;
import com.example.base.ApiResponse;
import com.example.base.RestApiV1;
import com.example.domain.model.User;
import com.example.dto.request.LoginRequestDto;
import com.example.dto.request.RegisterUserRequestDto;
import lombok.RequiredArgsConstructor;
import com.example.mapper.AuthMapper;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

@RestApiV1
@RequiredArgsConstructor
public class AuthController {

    private final AuthUseCase authUseCase;
    private final AuthMapper authMapper;

    @PostMapping("/auth/register")
    public ResponseEntity<?> register(@RequestBody RegisterUserRequestDto requestDto) {
        RegisterCommand command = authMapper.toCommand(requestDto);
        UserResponse response = authUseCase.register(command);

        return ApiResponse.success(response);
    }

    @PostMapping("/auth/login")
    public ResponseEntity<?> login(@RequestBody LoginRequestDto requestDto) {
        LoginCommand command = authMapper.toCommand(requestDto);
        LoginResponse response = authUseCase.login(command);
        return ApiResponse.success(response);
    }
}
