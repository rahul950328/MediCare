package com.rahul.medicare.service;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.rahul.medicare.dto.DoctorProfileRequest;
import com.rahul.medicare.dto.DoctorProfileResponse;
import com.rahul.medicare.entity.Department;
import com.rahul.medicare.entity.DoctorProfile;
import com.rahul.medicare.entity.User;
import com.rahul.medicare.repository.DepartmentRepository;
import com.rahul.medicare.repository.DoctorProfileRepository;
import com.rahul.medicare.repository.UserRepository;

@Service
public class DoctorProfileService {

    private final DoctorProfileRepository doctorProfileRepository;
    private final UserRepository userRepository;
    private final DepartmentRepository departmentRepository;

    public DoctorProfileService(
            DoctorProfileRepository doctorProfileRepository,
            UserRepository userRepository,
            DepartmentRepository departmentRepository) {

        this.doctorProfileRepository = doctorProfileRepository;
        this.userRepository = userRepository;
        this.departmentRepository = departmentRepository;
    }

    @Transactional
    public DoctorProfileResponse createDoctorProfile(
            DoctorProfileRequest request) {

        User user = userRepository.findById(request.getUserId())
                .orElseThrow(() ->
                    new RuntimeException("User not found"));

        boolean isDoctor = user.getRoles().stream()
                .anyMatch(role -> role.getName().equals("DOCTOR"));

        if (!isDoctor) {
            throw new IllegalArgumentException(
                "Selected user does not have DOCTOR role");
        }

        if (doctorProfileRepository.existsByUserId(user.getId())) {
            throw new IllegalArgumentException(
                "Doctor profile already exists");
        }

        Department department = departmentRepository
                .findById(request.getDepartmentId())
                .orElseThrow(() ->
                    new RuntimeException("Department not found"));

        if (!department.isActive()) {
            throw new IllegalArgumentException(
                "Cannot assign an inactive department");
        }

        DoctorProfile profile = new DoctorProfile();
        profile.setUser(user);
        profile.setDepartment(department);
        profile.setSpecialization(request.getSpecialization().trim());
        profile.setQualification(request.getQualification().trim());
        profile.setExperienceYears(request.getExperienceYears());
        profile.setConsultationFee(request.getConsultationFee());
        profile.setBio(request.getBio());

        DoctorProfile savedProfile =
                doctorProfileRepository.save(profile);

        return convertToResponse(savedProfile);
    }

    @Transactional(readOnly = true)
    public List<DoctorProfileResponse> getAllDoctorProfiles() {

        return doctorProfileRepository.findAll()
                .stream()
                .map(this::convertToResponse)
                .toList();
    }
    
    @Transactional(readOnly = true)
    public DoctorProfileResponse getDoctorProfileById(Long id) {

        DoctorProfile profile = doctorProfileRepository.findById(id)
                .orElseThrow(() ->
                    new RuntimeException("Doctor profile not found"));

        return convertToResponse(profile);
    }
    
    @Transactional
    public DoctorProfileResponse updateDoctorProfile(
            Long id, DoctorProfileRequest request) {

        DoctorProfile profile = doctorProfileRepository.findById(id)
                .orElseThrow(() ->
                    new RuntimeException("Doctor profile not found"));

        User user = userRepository.findById(request.getUserId())
                .orElseThrow(() ->
                    new RuntimeException("User not found"));

        boolean isDoctor = user.getRoles().stream()
                .anyMatch(role -> role.getName().equals("DOCTOR"));

        if (!isDoctor) {
            throw new IllegalArgumentException(
                "Selected user does not have DOCTOR role");
        }

        if (!profile.getUser().getId().equals(user.getId())
                && doctorProfileRepository.existsByUserId(user.getId())) {
            throw new IllegalArgumentException(
                "This doctor already has a profile");
        }

        Department department = departmentRepository
                .findById(request.getDepartmentId())
                .orElseThrow(() ->
                    new RuntimeException("Department not found"));

        if (!department.isActive()) {
            throw new IllegalArgumentException(
                "Cannot assign an inactive department");
        }

        profile.setUser(user);
        profile.setDepartment(department);
        profile.setSpecialization(request.getSpecialization().trim());
        profile.setQualification(request.getQualification().trim());
        profile.setExperienceYears(request.getExperienceYears());
        profile.setConsultationFee(request.getConsultationFee());
        profile.setBio(request.getBio());

        DoctorProfile updatedProfile =
                doctorProfileRepository.save(profile);

        return convertToResponse(updatedProfile);
    }
    
    @Transactional
    public DoctorProfileResponse updateDoctorAvailability(
            Long id, boolean available) {

        DoctorProfile profile = doctorProfileRepository.findById(id)
                .orElseThrow(() ->
                    new RuntimeException("Doctor profile not found"));

        profile.setAvailable(available);

        DoctorProfile updatedProfile =
                doctorProfileRepository.save(profile);

        return convertToResponse(updatedProfile);
    }

    private DoctorProfileResponse convertToResponse(
            DoctorProfile profile) {

        User user = profile.getUser();

        return new DoctorProfileResponse(
                profile.getId(),
                user.getId(),
                user.getFullName(),
                user.getEmail(),
                profile.getDepartment().getName(),
                profile.getSpecialization(),
                profile.getQualification(),
                profile.getExperienceYears(),
                profile.getConsultationFee(),
                profile.getBio(),
                profile.isAvailable()
        );
    }
}