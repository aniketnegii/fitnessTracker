package com.fitness.userservice.controller;

import com.fitness.userservice.dto.RegisterRequest;
import com.fitness.userservice.dto.UserResponse;
import com.fitness.userservice.services.UserService;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/users")
@AllArgsConstructor
public class UserController {

    private UserService userService;

    @GetMapping("/{userId}")
    public ResponseEntity<UserResponse> getUserData(@PathVariable String userId){
        return ResponseEntity.ok(userService.getUserData(userId));
    }

    @PostMapping("/register")
    public ResponseEntity<UserResponse> registerUser(@Valid @RequestBody RegisterRequest requestBody){
        return ResponseEntity.ok(userService.registerUser(requestBody));
    }

    @GetMapping("/{userId}/validateUser")
    public ResponseEntity<Boolean> validateUserId(@PathVariable String userId){
        return ResponseEntity.ok(userService.validateUserId(userId));
    }
}
