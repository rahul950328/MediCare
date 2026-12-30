/*
 Login successful झाल्यावर server user ला JWT Token देईल.
 हा token पुढे protected APIs access करण्यासाठी वापरला जाईल.
 */
package com.rahul.medicare.dto;

import java.util.Set;

// Successful login नंतर client ला मिळणारा response.
public class LoginResponse {

    // JWT authentication token.
    private String token;

    // Token चा प्रकार.
    private String tokenType = "Bearer";

    // Logged-in user ची माहिती.
    private Long userId;
    private String fullName;
    private String email;

    // User चे roles.
    private Set<String> roles;

    // Default constructor.
    public LoginResponse() {
    }

    // Login response तयार करण्यासाठी constructor.
    public LoginResponse(
            String token,
            Long userId,
            String fullName,
            String email,
            Set<String> roles) {

        this.token = token;
        this.userId = userId;
        this.fullName = fullName;
        this.email = email;
        this.roles = roles;
    }

    // Getters.
    public String getToken() {
        return token;
    }

    public String getTokenType() {
        return tokenType;
    }

    public Long getUserId() {
        return userId;
    }

    public String getFullName() {
        return fullName;
    }

    public String getEmail() {
        return email;
    }

    public Set<String> getRoles() {
        return roles;
    }
}
