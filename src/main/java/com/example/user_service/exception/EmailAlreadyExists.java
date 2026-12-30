package com.example.user_service.exception;

public class EmailAlreadyExists extends RuntimeException{

    public EmailAlreadyExists(String email) {
        super("Email already present " +email);
    }
}
