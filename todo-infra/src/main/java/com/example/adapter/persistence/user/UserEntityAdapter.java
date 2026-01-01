package com.example.adapter.persistence.user;

import com.example.application.user.port.out.UserRepository;
import com.example.adapter.persistence.user.entity.UserEntity;
import com.example.adapter.persistence.user.mapper.UserMapper;
import com.example.domain.model.User;
import lombok.RequiredArgsConstructor;
import com.example.adapter.persistence.user.repository.UserEntityRepository;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

@RequiredArgsConstructor
@Component
public class UserEntityAdapter implements UserRepository {

    private final UserEntityRepository userEntityRepository;
    private final UserMapper userMapper;

    @Override
    public boolean existsByEmail(String email) {
        return userEntityRepository.existsByEmail(email);
    }

    @Override
    public boolean existsByUsername(String username) {
        return userEntityRepository.existsByUsername(username);
    }

    @Override
    public Optional<User> findByUsername(String username) {
        Optional<UserEntity> entity = userEntityRepository.findByUsername(username);
        return Optional.ofNullable(userMapper.toDomain(entity.get()));
    }

    @Transactional
    @Override
    public User save(User user) {
        UserEntity entity = userMapper.toInfra(user);
        return userMapper.toDomain(userEntityRepository.save(entity));
    }
}
