package com.eexample.onlinequiz.service;

import org.springframework.stereotype.Service;

import com.eexample.onlinequiz.entity.User;
import com.eexample.onlinequiz.repository.UserRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository = null;

    public User getUserById(Long userId) {

        return userRepository.findById(userId)
                .orElseThrow(() ->
                        new RuntimeException("User not found"));
    }

    public User getUserByEmail(String email) {

        return userRepository.findByEmail(email)
                .orElseThrow(() ->
                        new RuntimeException("User not found"));
    }

    public boolean emailExists(String email) {

        return userRepository.existsByEmail(email);
    }
}