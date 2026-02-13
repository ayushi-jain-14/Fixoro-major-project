package com.example.demo.repository;

import com.example.demo.model.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Long> {
    User findByName(String username);

    Optional<User> findByNameAndPasswordAndRole(
            String name,
            String password,
            String role);
}
