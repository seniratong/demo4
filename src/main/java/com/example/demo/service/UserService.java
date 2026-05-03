package com.example.demo.service;

import com.example.demo.entity.User;

public interface UserService {
    User register(User user);
    boolean existsByUsername(String username);
    User findByUsername(String username);
}