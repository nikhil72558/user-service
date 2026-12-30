package com.example.user_service.service;

import com.example.user_service.dto.UserRequest;
import com.example.user_service.dto.UserResponse;
import com.example.user_service.entity.User;

import java.util.List;

public interface UserService {

    UserResponse save(UserRequest user);

    UserResponse update (Long id,UserRequest user);

    void delete (Long id);

    List<UserResponse> getAllUsers();

    UserResponse getUserById(Long id);
}
