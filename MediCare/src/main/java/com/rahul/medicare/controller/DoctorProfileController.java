package com.rahul.medicare.controller;

import java.util.List;

import jakarta.validation.Valid;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.rahul.medicare.dto.DoctorProfileRequest;
import com.rahul.medicare.dto.DoctorProfileResponse;
import com.rahul.medicare.service.DoctorProfileService;

@RestController
@RequestMapping("/api/admin/doctors")
public class DoctorProfileController {

    private final DoctorProfileService doctorProfileService;

    public DoctorProfileController(
            DoctorProfileService doctorProfileService) {

        this.doctorProfileService = doctorProfileService;
    }

    @PostMapping
    public ResponseEntity<DoctorProfileResponse> createDoctorProfile(
            @Valid @RequestBody DoctorProfileRequest request) {

        DoctorProfileResponse response =
                doctorProfileService.createDoctorProfile(request);

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(response);
    }

    @GetMapping
    public ResponseEntity<List<DoctorProfileResponse>> getAllDoctors() {

        return ResponseEntity.ok(
                doctorProfileService.getAllDoctorProfiles());
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<DoctorProfileResponse> getDoctorById(
            @PathVariable Long id) {

        return ResponseEntity.ok(
                doctorProfileService.getDoctorProfileById(id));
    }
    
    @PutMapping("/{id}")
    public ResponseEntity<DoctorProfileResponse> updateDoctorProfile(
            @PathVariable Long id,
            @Valid @RequestBody DoctorProfileRequest request) {

        return ResponseEntity.ok(
                doctorProfileService.updateDoctorProfile(id, request));
    }
    
    @PatchMapping("/{id}/availability")
    public ResponseEntity<DoctorProfileResponse> updateAvailability(
            @PathVariable Long id,
            @RequestParam boolean available) {

        return ResponseEntity.ok(
                doctorProfileService.updateDoctorAvailability(id, available));
    }
}