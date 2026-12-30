
package com.rahul.medicare.dto;

import java.util.Set;

public class UserResponse {

    private Long id;
    private String fullName;
    private String email;
    private String phone;
    private Set<String> roles;
    private boolean active;

    public UserResponse() {
    }

    public UserResponse(
            Long id,
            String fullName,
            String email,
            String phone,
            Set<String> roles,
            boolean active) {

        this.id = id;
        this.fullName = fullName;
        this.email = email;
        this.phone = phone;
        this.roles = roles;
        this.active = active;
    }

    public Long getId() {
        return id;
    }

    public String getFullName() {
        return fullName;
    }

    public String getEmail() {
        return email;
    }

    public String getPhone() {
        return phone;
    }

    public Set<String> getRoles() {
        return roles;
    }

    public boolean isActive() {
        return active;
    }
}
