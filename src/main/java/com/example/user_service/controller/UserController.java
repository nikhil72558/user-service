package com.example.user_service.controller;

import com.example.user_service.dto.UserRequest;
import com.example.user_service.dto.UserResponse;
import com.example.user_service.service.UserService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/users")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @PostMapping
    public ResponseEntity<UserResponse> createUser ( @RequestBody final UserRequest request){
        UserResponse savedUser = userService.save(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(savedUser);
    }


    @PutMapping ("/{id}")
    public ResponseEntity<UserResponse> updateUser (@PathVariable long id, @RequestBody final UserRequest request){
        UserResponse savedUser = userService.update(id,request);
        return ResponseEntity.ok(savedUser);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String>  deleteUser (@PathVariable long id) {
        userService.delete(id);
        return ResponseEntity.status(HttpStatus.NO_CONTENT).body("success");
    }

    @GetMapping
    public ResponseEntity<List<UserResponse>> getUsers() {
        return ResponseEntity.ok(userService.getAllUsers());

    }


}
