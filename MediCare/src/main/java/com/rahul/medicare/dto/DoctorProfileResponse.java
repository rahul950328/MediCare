package com.rahul.medicare.dto;

import java.math.BigDecimal;

public class DoctorProfileResponse {

    private Long id;
    private Long userId;
    private String fullName;
    private String email;
    private String departmentName;
    private String specialization;
    private String qualification;
    private Integer experienceYears;
    private BigDecimal consultationFee;
    private String bio;
    private boolean available;

    public DoctorProfileResponse() {
    }

    public DoctorProfileResponse(
            Long id,
            Long userId,
            String fullName,
            String email,
            String departmentName,
            String specialization,
            String qualification,
            Integer experienceYears,
            BigDecimal consultationFee,
            String bio,
            boolean available) {

        this.id = id;
        this.userId = userId;
        this.fullName = fullName;
        this.email = email;
        this.departmentName = departmentName;
        this.specialization = specialization;
        this.qualification = qualification;
        this.experienceYears = experienceYears;
        this.consultationFee = consultationFee;
        this.bio = bio;
        this.available = available;
    }

    public Long getId() { return id; }
    public Long getUserId() { return userId; }
    public String getFullName() { return fullName; }
    public String getEmail() { return email; }
    public String getDepartmentName() { return departmentName; }
    public String getSpecialization() { return specialization; }
    public String getQualification() { return qualification; }
    public Integer getExperienceYears() { return experienceYears; }
    public BigDecimal getConsultationFee() { return consultationFee; }
    public String getBio() { return bio; }
    public boolean isAvailable() { return available; }
}