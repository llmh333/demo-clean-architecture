package com.example.adapter.persistence.user.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "users")
@AllArgsConstructor
@NoArgsConstructor
@Data
@Builder
public class UserEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private String id;

    @Column(columnDefinition = "varchar(100)", unique = true, nullable = false, updatable = false)
    private String username;

    @Column(columnDefinition = "varchar(255)", nullable = false)
    private String password;

    @Column(columnDefinition = "varchar(100)", unique = true, nullable = false, updatable = false)
    private String email;

    @Column(columnDefinition = "varchar(100)", nullable = false)
    private String firstName;

    @Column(columnDefinition = "varchar(100)", nullable = false)
    private String lastName;
}
