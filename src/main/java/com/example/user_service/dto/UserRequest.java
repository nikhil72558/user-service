package com.example.user_service.dto;

import jakarta.persistence.Column;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class UserRequest {


    private Long id;
    @NotBlank
    @Email
    private String email;
    @NotBlank
    @Size(min = 2,max = 50,message = "First name should be min 2 characters and max 50 characters.")
    private String firstName;
    @Size(min = 2,max = 50,message = "Last name should be min 2 characters and max 50 characters.")
    private String lastName;
    private int age;
    @NotBlank
    private String status; //ACTIVE,INACTIVE
}
