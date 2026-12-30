
package com.rahul.medicare.service;

import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.stream.Collectors;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.rahul.medicare.dto.CreateUserRequest;
import com.rahul.medicare.dto.RegisterRequest;
import com.rahul.medicare.dto.UserResponse;
import com.rahul.medicare.entity.Role;
import com.rahul.medicare.entity.User;
import com.rahul.medicare.repository.RoleRepository;
import com.rahul.medicare.repository.UserRepository;

@Service
public class UserService {

    private final UserRepository userRepository;
    private final RoleRepository roleRepository;
    private final PasswordEncoder passwordEncoder;

    public UserService(
            UserRepository userRepository,
            RoleRepository roleRepository,
            PasswordEncoder passwordEncoder) {

        this.userRepository = userRepository;
        this.roleRepository = roleRepository;
        this.passwordEncoder = passwordEncoder;
    }

    // Patient self-registration
    @Transactional
    public User registerPatient(RegisterRequest request) {

        String email = request.getEmail().trim()
                .toLowerCase(Locale.ROOT);

        if (userRepository.existsByEmail(email)) {
            throw new IllegalArgumentException(
                    "Email is already registered");
        }

        Role patientRole = findRole("PATIENT");

        User user = new User();
        user.setFullName(request.getFullName().trim());
        user.setEmail(email);
        user.setPassword(
                passwordEncoder.encode(request.getPassword()));
        user.setPhone(request.getPhone());
        user.setRoles(new HashSet<>());

        user.getRoles().add(patientRole);

        return userRepository.save(user);
    }

    // Admin creates Doctor or Receptionist
    @Transactional
    public UserResponse createStaffUser(CreateUserRequest request) {

        String email = request.getEmail().trim()
                .toLowerCase(Locale.ROOT);

        if (userRepository.existsByEmail(email)) {
            throw new IllegalArgumentException(
                    "Email is already registered");
        }

        String roleName = request.getRole().trim()
                .toUpperCase(Locale.ROOT);

        if (!roleName.equals("DOCTOR")
                && !roleName.equals("RECEPTIONIST")) {

            throw new IllegalArgumentException(
                    "Only DOCTOR and RECEPTIONIST roles are allowed");
        }

        Role role = findRole(roleName);

        User user = new User();

        user.setFullName(request.getFullName().trim());
        user.setEmail(email);
        user.setPassword(
                passwordEncoder.encode(request.getPassword()));
        user.setPhone(request.getPhone());
        user.setActive(true);

        Set<Role> roles = new HashSet<>();
        roles.add(role);

        user.setRoles(roles);

        User savedUser = userRepository.save(user);

        return convertToResponse(savedUser);
    }

    // Admin gets all users
    @Transactional(readOnly = true)
    public List<UserResponse> getAllUsers() {

        return userRepository.findAll()
                .stream()
                .map(this::convertToResponse)
                .toList();
    }

    // Find user by email
    @Transactional(readOnly = true)
    public User findByEmail(String email) {

        return userRepository.findByEmail(email)
                .orElseThrow(() ->
                    new RuntimeException("User not found"));
    }

    public boolean emailExists(String email) {
        return userRepository.existsByEmail(email);
    }

    // Find role by name
    private Role findRole(String roleName) {

        return roleRepository.findAll()
                .stream()
                .filter(role ->
                    role.getName().equals(roleName))
                .findFirst()
                .orElseThrow(() ->
                    new RuntimeException(
                        roleName + " role not found"));
    }

    // Convert User entity into safe response DTO
    private UserResponse convertToResponse(User user) {

        Set<String> roles = user.getRoles()
                .stream()
                .map(Role::getName)
                .collect(Collectors.toCollection(LinkedHashSet::new));

        return new UserResponse(
                user.getId(),
                user.getFullName(),
                user.getEmail(),
                user.getPhone(),
                roles,
                user.isActive()
        );
    }
}
