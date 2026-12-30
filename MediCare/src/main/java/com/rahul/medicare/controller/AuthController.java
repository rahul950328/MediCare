
package com.rahul.medicare.controller;

import jakarta.validation.Valid;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.rahul.medicare.dto.ApiResponse;
import com.rahul.medicare.dto.LoginRequest;
import com.rahul.medicare.dto.LoginResponse;
import com.rahul.medicare.dto.RegisterRequest;

import com.rahul.medicare.entity.User;

import com.rahul.medicare.service.UserService;
import com.rahul.medicare.service.LoginService;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final UserService userService;
    private final LoginService loginService;

    // Constructor injection
    public AuthController(
            UserService userService,
            LoginService loginService) {

        this.userService = userService;
        this.loginService = loginService;
    }

    // Patient registration API
    @PostMapping("/register")
    public ResponseEntity<ApiResponse> register(
            @Valid @RequestBody RegisterRequest request) {

        User user = userService.registerPatient(request);

        ApiResponse response = new ApiResponse(
                true,
                "Registration successful. User ID: " + user.getId()
        );

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(response);
    }

    // User login API
    @PostMapping("/login")
    public ResponseEntity<LoginResponse> login(
            @Valid @RequestBody LoginRequest request) {

        LoginResponse response = loginService.login(request);

        return ResponseEntity.ok(response);
    }
}
