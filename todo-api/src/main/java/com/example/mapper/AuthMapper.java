package com.example.mapper;

import com.example.application.auth.port.in.command.LoginCommand;
import com.example.application.auth.port.in.command.RegisterCommand;
import com.example.application.user.port.in.command.CreateUserCommand;
import com.example.dto.request.LoginRequestDto;
import com.example.dto.request.RegisterUserRequestDto;
import com.example.dto.response.UserResponseDto;
import com.example.domain.model.User;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface AuthMapper {

    RegisterCommand toCommand(RegisterUserRequestDto requestDto);
    LoginCommand toCommand(LoginRequestDto requestDto);

    UserResponseDto toResponse(User user);
}
