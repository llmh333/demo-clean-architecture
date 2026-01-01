package com.example.application.user.port.out;

import com.example.domain.model.User;

import java.util.Optional;

public interface UserRepository {
    boolean existsByEmail(String email);
    boolean existsByUsername(String username);

    Optional<User> findByUsername(String username);
    User save(User user);

}
