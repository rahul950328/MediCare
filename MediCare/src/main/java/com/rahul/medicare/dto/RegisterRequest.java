//DTO म्हणजे Data Transfer Object. Client कडून server कडे कोणता data येणार आहे हे यात define करतो.
package com.rahul.medicare.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

// Registration API कडून येणारा request data.
public class RegisterRequest {

    // User चे पूर्ण नाव रिकामे नसावे.
    @NotBlank(message = "Full name is required")
    private String fullName;

    // Email रिकामा नसावा आणि योग्य email format मध्ये असावा.
    @NotBlank(message = "Email is required")
    @Email(message = "Enter a valid email address")
    private String email;

    // Password कमीत कमी 8 characters चा असावा.
    @NotBlank(message = "Password is required")
    @Size(min = 8, message = "Password must contain at least 8 characters")
    private String password;

    // Phone number.
    @NotBlank(message = "Phone number is required")
    private String phone;

    // Default constructor.
    public RegisterRequest() {
    }

    // Getters आणि Setters.
    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }
}
