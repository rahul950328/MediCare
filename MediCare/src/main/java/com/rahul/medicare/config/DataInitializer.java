
package com.rahul.medicare.config;

import java.util.HashSet;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

import com.rahul.medicare.entity.Role;
import com.rahul.medicare.entity.User;
import com.rahul.medicare.repository.RoleRepository;
import com.rahul.medicare.repository.UserRepository;

@Configuration
public class DataInitializer {

    @Value("${app.admin.email:}")
    private String adminEmail;

    @Value("${app.admin.password:}")
    private String adminPassword;

    @Bean
    CommandLineRunner initializeData(
            RoleRepository roleRepository,
            UserRepository userRepository,
            PasswordEncoder passwordEncoder) {

        return args -> {

            // Create default roles
            String[] roles = {
                "ADMIN", "DOCTOR", "PATIENT", "RECEPTIONIST"
            };

            for (String roleName : roles) {

                boolean exists = roleRepository.findAll()
                        .stream()
                        .anyMatch(role ->
                            role.getName().equals(roleName));

                if (!exists) {
                    roleRepository.save(new Role(roleName));
                    System.out.println("Created role: " + roleName);
                }
            }

            // Create Admin account if credentials are configured
            if (adminEmail == null || adminEmail.isBlank()
                    || adminPassword == null || adminPassword.length() < 12) {

                System.out.println(
                    "Admin account not created. Configure ADMIN_EMAIL and "
                    + "ADMIN_PASSWORD environment variables."
                );

                return;
            }

            if (userRepository.existsByEmail(adminEmail)) {
                System.out.println("Admin account already exists.");
                return;
            }

            Role adminRole = roleRepository.findAll()
                    .stream()
                    .filter(role -> role.getName().equals("ADMIN"))
                    .findFirst()
                    .orElseThrow(() ->
                        new RuntimeException("ADMIN role not found"));

            User admin = new User();

            admin.setFullName("System Administrator");
            admin.setEmail(adminEmail);
            admin.setPassword(passwordEncoder.encode(adminPassword));
            admin.setPhone("0000000000");
            admin.setActive(true);

            HashSet<Role> adminRoles = new HashSet<>();
            adminRoles.add(adminRole);

            admin.setRoles(adminRoles);

            userRepository.save(admin);

            System.out.println("Default Admin account created successfully.");
        };
    }
}
