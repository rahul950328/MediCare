
package com.rahul.medicare.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.rahul.medicare.entity.PatientProfile;

@Repository
public interface PatientProfileRepository
        extends JpaRepository<PatientProfile, Long> {

    Optional<PatientProfile> findByUserId(Long userId);

    boolean existsByUserId(Long userId);
    
    Optional<PatientProfile> findByUserEmail(String email);
}
