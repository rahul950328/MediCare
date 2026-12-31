
package com.rahul.medicare.service;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.rahul.medicare.dto.DepartmentRequest;
import com.rahul.medicare.entity.Department;
import com.rahul.medicare.repository.DepartmentRepository;

@Service
public class DepartmentService {

    private final DepartmentRepository departmentRepository;

    public DepartmentService(DepartmentRepository departmentRepository) {
        this.departmentRepository = departmentRepository;
    }

    @Transactional
    public Department createDepartment(DepartmentRequest request) {

        String name = request.getName().trim();

        if (departmentRepository.existsByNameIgnoreCase(name)) {
            throw new IllegalArgumentException(
                "Department already exists"
            );
        }

        Department department = new Department();
        department.setName(name);
        department.setDescription(request.getDescription());

        return departmentRepository.save(department);
    }

    @Transactional(readOnly = true)
    public List<Department> getAllDepartments() {
        return departmentRepository.findAll();
    }

    @Transactional(readOnly = true)
    public Department getDepartmentById(Long id) {
        return departmentRepository.findById(id)
            .orElseThrow(() ->
                new RuntimeException("Department not found")
            );
    }

    @Transactional
    public Department updateDepartment(Long id, DepartmentRequest request) {

        Department department = getDepartmentById(id);
        String name = request.getName().trim();

        departmentRepository.findByNameIgnoreCase(name)
            .filter(existing -> !existing.getId().equals(id))
            .ifPresent(existing -> {
                throw new IllegalArgumentException(
                    "Department name already exists"
                );
            });

        department.setName(name);
        department.setDescription(request.getDescription());

        return departmentRepository.save(department);
    }

    @Transactional
    public void deleteDepartment(Long id) {
        Department department = getDepartmentById(id);
        department.setActive(false);
        departmentRepository.save(department);
    }
}
