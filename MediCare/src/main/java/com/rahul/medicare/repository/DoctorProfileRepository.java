package com.rahul.medicare.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.rahul.medicare.entity.DoctorProfile;

@Repository
public interface DoctorProfileRepository
        extends JpaRepository<DoctorProfile, Long> {

    Optional<DoctorProfile> findByUserId(Long userId);

    boolean existsByUserId(Long userId);

    List<DoctorProfile> findByDepartmentId(Long departmentId);

    Optional<DoctorProfile> findByIdAndAvailableTrue(Long id);
}