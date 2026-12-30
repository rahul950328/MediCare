
package com.rahul.medicare.controller;

import java.util.List;

import jakarta.validation.Valid;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.rahul.medicare.dto.ApiResponse;
import com.rahul.medicare.dto.CreateUserRequest;
import com.rahul.medicare.dto.UserResponse;
import com.rahul.medicare.service.UserService;

@RestController
@RequestMapping("/api/admin/users")
public class AdminUserController {

    private final UserService userService;

    public AdminUserController(UserService userService) {
        this.userService = userService;
    }

    // Create Doctor or Receptionist
    @PostMapping
    public ResponseEntity<UserResponse> createStaffUser(
            @Valid @RequestBody CreateUserRequest request) {

        UserResponse response =
                userService.createStaffUser(request);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(response);
    }

    // Get all users
    @GetMapping
    public ResponseEntity<List<UserResponse>> getAllUsers() {

        List<UserResponse> users =
                userService.getAllUsers();

        return ResponseEntity.ok(users);
    }
}
