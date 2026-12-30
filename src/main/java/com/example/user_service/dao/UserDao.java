package com.example.user_service.dao;

import com.example.user_service.entity.User;

import java.util.List;
import java.util.Optional;

public interface UserDao {

    List<User> getUsers();

    User save (User user);

    User update (User user);

    void delete (Long id);

    Optional<User> findById(Long id);

    boolean existsByEmail (String email);


}
