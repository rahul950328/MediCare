
package com.rahul.medicare.controller;
import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.rahul.medicare.dto.ApiResponse;
import com.rahul.medicare.dto.PatientProfileRequest;
import com.rahul.medicare.dto.PatientProfileResponse;
import com.rahul.medicare.service.PatientProfileService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/admin/patients")
public class PatientProfileController {

    private final PatientProfileService patientProfileService;

    public PatientProfileController(
            PatientProfileService patientProfileService) {

        this.patientProfileService = patientProfileService;
    }

    @PostMapping
    public ResponseEntity<PatientProfileResponse> createPatientProfile(
            @Valid @RequestBody PatientProfileRequest request) {

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(patientProfileService.createPatientProfile(request));
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<PatientProfileResponse> getPatientProfileById(
            @PathVariable Long id) {

        return ResponseEntity.ok(
            patientProfileService.getPatientProfileById(id)
        );
    }
    
    @PutMapping("/{id}")
    public ResponseEntity<PatientProfileResponse> updatePatientProfile(
            @PathVariable Long id,
            @Valid @RequestBody PatientProfileRequest request) {

        return ResponseEntity.ok(
            patientProfileService.updatePatientProfile(id, request)
        );
    }
    
    @PatchMapping("/{id}/deactivate")
    public ResponseEntity<ApiResponse> deactivatePatientProfile(
            @PathVariable Long id) {

        patientProfileService.deactivatePatientProfile(id);

        return ResponseEntity.ok(
            new ApiResponse(true, "Patient profile deactivated successfully")
        );
    }

    @GetMapping
    public ResponseEntity<List<PatientProfileResponse>> getAllPatients() {

        return ResponseEntity.ok(
                patientProfileService.getAllPatientProfiles());
    }
}
