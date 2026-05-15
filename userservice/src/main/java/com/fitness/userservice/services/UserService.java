package com.fitness.userservice.services;

import com.fitness.userservice.dto.RegisterRequest;
import com.fitness.userservice.dto.UserResponse;
import com.fitness.userservice.models.User;
import com.fitness.userservice.models.UserRole;
import com.fitness.userservice.repositories.UserRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor
public class UserService {

    private final UserRepository userRepository;

    public UserResponse registerUser(RegisterRequest requestBody) {

        if(userRepository.existsByEmail(requestBody.getEmail())){
            throw new RuntimeException("Email already exists.");
        }

        User user = new User();
        user.setEmail(requestBody.getEmail());
        user.setFirstName(requestBody.getFirstName());
        user.setLastName(requestBody.getLastName());
        user.setPassword(requestBody.getPassword());
        user.setRole(UserRole.USER);

        User savedUser = userRepository.save(user);

        UserResponse userResponse = new UserResponse();
        userResponse.setEmail(savedUser.getEmail());
        userResponse.setFirstName(savedUser.getFirstName());
        userResponse.setLastName(savedUser.getLastName());
        userResponse.setId(savedUser.getId());
        userResponse.setPassword(savedUser.getPassword());
        userResponse.setCreatedAt(savedUser.getCreatedAt());
        userResponse.setUpdatedAt(savedUser.getUpdatedAt());

        return userResponse;
    }

    public UserResponse getUserData(String userId) {
        User userData = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException(("User doesn't exists.")));

        UserResponse userResponse = new UserResponse();
        userResponse.setEmail(userData.getEmail());
        userResponse.setFirstName(userData.getFirstName());
        userResponse.setLastName(userData.getLastName());
        userResponse.setId(userData.getId());
        userResponse.setCreatedAt(userData.getCreatedAt());
        userResponse.setUpdatedAt(userData.getUpdatedAt());

        return userResponse;
    }

    public Boolean validateUserId(String userId) {
        return userRepository.existsById(userId);
    }
}
