package com.example.adapter.persistence.user.mapper;

import com.example.adapter.persistence.user.entity.UserEntity;
import com.example.domain.model.User;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface UserMapper {

    User toDomain(UserEntity userEntity);
    UserEntity toInfra(User user);
}
