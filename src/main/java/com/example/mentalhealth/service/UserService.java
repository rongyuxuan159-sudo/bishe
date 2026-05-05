package com.example.mentalhealth.service;

import com.example.mentalhealth.entity.UserEntity;

public interface UserService {
    UserEntity findByUsername(String username);
    UserEntity findById(Long id);
    void save(UserEntity user);
    void update(UserEntity user);
    boolean checkPassword(UserEntity user, String password);
    boolean checkPassword(String rawPassword, String encodedPassword);
}
