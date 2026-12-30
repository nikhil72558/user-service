package com.example.user_service.service.impl;

import com.example.user_service.dao.UserDao;
import com.example.user_service.dto.UserRequest;
import com.example.user_service.dto.UserResponse;
import com.example.user_service.entity.User;
import com.example.user_service.exception.EmailAlreadyExists;
import com.example.user_service.exception.UserNotFoundException;
import com.example.user_service.service.UserService;
import com.example.user_service.utls.Mapper;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class UserServiceImpl implements UserService {

    private final UserDao userDao;

    public UserServiceImpl(UserDao userDao) {
        this.userDao = userDao;
    }

    @Override
    public UserResponse save(UserRequest user) {

        if (userDao.existsByEmail(user.getEmail())) {
            throw new EmailAlreadyExists(user.getEmail());
        }
        User entity = Mapper.mapToEntity(user);
        User savedUser = userDao.save(entity);
        return Mapper.mapToResponse(savedUser);
    }

    @Override
    public UserResponse update(Long id,UserRequest user) {
        Optional<User> exitingUser = userDao.findById(id);

        if (exitingUser.isEmpty()) {
            throw new UserNotFoundException(user.getId());
        }
        user.setId(id);
        User entity = Mapper.mapToEntity(user);
        User savedUser = userDao.save(entity);
        return Mapper.mapToResponse(savedUser);
    }

    @Override
    public void delete(Long id) {
        Optional<User> exitingUser = userDao.findById(id);

        if (exitingUser.isEmpty()) {
            throw new UserNotFoundException(id);
        } else {
            userDao.delete(id);
        }
    }

    @Override
    public List<UserResponse> getAllUsers() {

        return userDao.getUsers().stream().map(user -> {
            UserResponse response = new UserResponse();
            return response = Mapper.mapToResponse(user);
        }).toList();
    }

    @Override
    public UserResponse getUserById(Long id) {
        return null;
    }
}
