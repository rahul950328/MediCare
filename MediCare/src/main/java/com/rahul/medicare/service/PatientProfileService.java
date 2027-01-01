
package com.rahul.medicare.service;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.rahul.medicare.dto.PatientProfileRequest;
import com.rahul.medicare.dto.PatientProfileResponse;
import com.rahul.medicare.entity.PatientProfile;
import com.rahul.medicare.entity.User;
import com.rahul.medicare.repository.PatientProfileRepository;
import com.rahul.medicare.repository.UserRepository;

@Service
public class PatientProfileService {

    private final PatientProfileRepository patientProfileRepository;
    private final UserRepository userRepository;

    public PatientProfileService(
            PatientProfileRepository patientProfileRepository,
            UserRepository userRepository) {

        this.patientProfileRepository = patientProfileRepository;
        this.userRepository = userRepository;
    }

    @Transactional
    public PatientProfileResponse createPatientProfile(
            PatientProfileRequest request) {

        User user = userRepository.findById(request.getUserId())
                .orElseThrow(() ->
                    new RuntimeException("User not found"));

        boolean isPatient = user.getRoles().stream()
                .anyMatch(role -> role.getName().equals("PATIENT"));

        if (!isPatient) {
            throw new IllegalArgumentException(
                "Selected user does not have PATIENT role");
        }

        if (patientProfileRepository.existsByUserId(user.getId())) {
            throw new IllegalArgumentException(
                "Patient profile already exists");
        }

        PatientProfile profile = new PatientProfile();

        profile.setUser(user);
        profile.setDateOfBirth(request.getDateOfBirth());
        profile.setGender(request.getGender());
        profile.setAddress(request.getAddress());
        profile.setBloodGroup(request.getBloodGroup());
        profile.setEmergencyContact(request.getEmergencyContact());

        PatientProfile savedProfile =
                patientProfileRepository.save(profile);

        return convertToResponse(savedProfile);
    }

    @Transactional(readOnly = true)
    public List<PatientProfileResponse> getAllPatientProfiles() {

        return patientProfileRepository.findAll()
                .stream()
                .map(this::convertToResponse)
                .toList();
    }
    
    @Transactional(readOnly = true)
    public PatientProfileResponse getPatientProfileById(Long id) {

        PatientProfile profile = patientProfileRepository.findById(id)
                .orElseThrow(() ->
                    new RuntimeException("Patient profile not found")
                );

        return convertToResponse(profile);
    }
    
    @Transactional
    public PatientProfileResponse updatePatientProfile(
            Long id, PatientProfileRequest request) {

        PatientProfile profile = patientProfileRepository.findById(id)
                .orElseThrow(() ->
                    new RuntimeException("Patient profile not found")
                );

        User user = userRepository.findById(request.getUserId())
                .orElseThrow(() ->
                    new RuntimeException("User not found")
                );

        boolean isPatient = user.getRoles().stream()
                .anyMatch(role -> role.getName().equals("PATIENT"));

        if (!isPatient) {
            throw new IllegalArgumentException(
                "User does not have PATIENT role"
            );
        }

        if (!profile.getUser().getId().equals(user.getId())
                && patientProfileRepository.existsByUserId(user.getId())) {
            throw new IllegalArgumentException(
                "This user already has a patient profile"
            );
        }

        profile.setUser(user);
        profile.setDateOfBirth(request.getDateOfBirth());
        profile.setGender(request.getGender());
        profile.setAddress(request.getAddress());
        profile.setBloodGroup(request.getBloodGroup());
        profile.setEmergencyContact(request.getEmergencyContact());

        PatientProfile updatedProfile =
                patientProfileRepository.save(profile);

        return convertToResponse(updatedProfile);
    }
    
    @Transactional
    public void deactivatePatientProfile(Long id) {

        PatientProfile profile = patientProfileRepository.findById(id)
                .orElseThrow(() ->
                    new RuntimeException("Patient profile not found")
                );

        profile.setActive(false);

        patientProfileRepository.save(profile);
    }

    private PatientProfileResponse convertToResponse(
            PatientProfile profile) {

        User user = profile.getUser();

        return new PatientProfileResponse(
                profile.getId(),
                profile.getUser().getId(),
                profile.getUser().getFullName(),
                profile.getUser().getEmail(),
                profile.getUser().getPhone(),
                profile.getDateOfBirth(),
                profile.getGender(),
                profile.getAddress(),
                profile.getBloodGroup(),
                profile.getEmergencyContact(),
                profile.isActive()
        );
    }
}
