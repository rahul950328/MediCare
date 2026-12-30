
package com.rahul.medicare.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.rahul.medicare.entity.User;
import com.rahul.medicare.service.UserService;

// हा class HTTP requests हाताळतो.
@RestController

// या controller चे सर्व API /api/users पासून सुरू होतील.
@RequestMapping("/api/users")
public class UserController {

    // Business logic साठी UserService वापरतो.
    private final UserService userService;

    // Constructor Injection.
    public UserController(UserService userService) {
        this.userService = userService;
    }

    // GET API: Email वापरून User शोधतो.
    // Example: GET /api/users/email/test@gmail.com
    @GetMapping("/email/{email}")
    public ResponseEntity<String> getUserByEmail(
            @PathVariable String email) {

        // Service मधून User शोधतो.
        User user = userService.findByEmail(email);

        // सध्या फक्त User चे नाव आणि email return करतो.
        // Password कधीही API response मध्ये पाठवत नाही.
        String response = "Name: " + user.getFullName()
                + ", Email: " + user.getEmail();

        return ResponseEntity.ok(response);
    }
}
