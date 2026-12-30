package com.example.user_service.dto;

import lombok.Data;

@Data
public class UserResponse {
    private Long id;
    private String email;
    private String firstName;
    private String lastName;
    private int age;
    private String status; //ACTIVE,INACTIVE
}
