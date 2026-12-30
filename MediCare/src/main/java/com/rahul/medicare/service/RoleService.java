
package com.rahul.medicare.service;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.rahul.medicare.entity.Role;
import com.rahul.medicare.repository.RoleRepository;

// हा class Role संबंधित business logic हाताळतो.
@Service
public class RoleService {

    // Database operations साठी Repository वापरतो.
    private final RoleRepository roleRepository;

    // Constructor Injection:
    // Spring आपोआप RoleRepository चा object provide करतो.
    public RoleService(RoleRepository roleRepository) {
        this.roleRepository = roleRepository;
    }

    // नवीन Role database मध्ये save करण्याची method.
    @Transactional
    public Role createRole(String roleName) {

        // Role चे नाव रिकामे किंवा null नसावे.
        if (roleName == null || roleName.isBlank()) {
            throw new IllegalArgumentException("Role name cannot be empty");
        }

        // नवीन Role object तयार करतो.
        Role role = new Role(roleName.trim().toUpperCase());

        // Role database मध्ये save करून परत करतो.
        return roleRepository.save(role);
    }
}
