package com.example.demo.service;

import com.example.demo.model.User;
import com.example.demo.repository.UserRepository;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class UserService {
    private final UserRepository repo;

    public UserService(UserRepository repo) {
        this.repo = repo;
    }

    public ResponseEntity<?> register(User user) {
        User existingUser = repo.findByName(user.getName());
        if (existingUser != null) {
            return ResponseEntity.status(HttpStatus.CONFLICT).body("User already exists!");
        }
        User savedUser = repo.save(user);
        return ResponseEntity.ok(savedUser);
    }

    public ResponseEntity<?> login(String name, String password, String role) {
        Optional<User> user = repo.findByNameAndPasswordAndRole(name, password, role);
        if (user.isPresent()) {
            return ResponseEntity.ok(user.get());
        } else {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Invalid credentials");
        }
    }
}
