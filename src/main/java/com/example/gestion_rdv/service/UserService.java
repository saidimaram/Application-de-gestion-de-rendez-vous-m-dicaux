package com.example.gestion_rdv.service;

import com.example.gestion_rdv.DTO.RegisterRequest;
import com.example.gestion_rdv.entity.User;

public interface UserService {
    User registerUser(RegisterRequest request);
    User login(String email, String password);
    User getUserById(Long id);
    User getUserByEmail(String email);
    User updateUser(Long id, User updatedUser);
    void deleteUser(Long id);
    boolean existsByEmail(String email);
}