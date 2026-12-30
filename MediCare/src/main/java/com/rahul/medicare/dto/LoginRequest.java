
package com.rahul.medicare.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

// Login API कडून येणारा request data.
public class LoginRequest {

    // User चा email रिकामा नसावा.
    @NotBlank(message = "Email is required")
    @Email(message = "Enter a valid email address")
    private String email;

    // Password रिकामा नसावा.
    @NotBlank(message = "Password is required")
    private String password;

    // Default constructor.
    public LoginRequest() {
    }

    // Email getter.
    public String getEmail() {
        return email;
    }

    // Email setter.
    public void setEmail(String email) {
        this.email = email;
    }

    // Password getter.
    public String getPassword() {
        return password;
    }

    // Password setter.
    public void setPassword(String password) {
        this.password = password;
    }
}
