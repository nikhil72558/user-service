package com.example.user_service.utls;

import com.example.user_service.dto.UserRequest;
import com.example.user_service.dto.UserResponse;
import com.example.user_service.entity.User;

public class Mapper {


    public static User mapToEntity(final UserRequest request) {
        User mappedUser = new User();
         mappedUser.setId(request.getId());
         mappedUser.setEmail(request.getEmail());
         mappedUser.setFirstName(request.getFirstName());
         mappedUser.setLastName(request.getLastName());
         mappedUser.setStatus(request.getStatus());
         mappedUser.setAge(request.getAge());
        return mappedUser;
    }

    public static UserResponse mapToResponse(final User entity) {
        UserResponse mappedUser = new UserResponse();
        mappedUser.setId(entity.getId());
        mappedUser.setEmail(entity.getEmail());
        mappedUser.setFirstName(entity.getFirstName());
        mappedUser.setLastName(entity.getLastName());
        mappedUser.setStatus(entity.getStatus());
        mappedUser.setAge(entity.getAge());
        return mappedUser;
    }
}
