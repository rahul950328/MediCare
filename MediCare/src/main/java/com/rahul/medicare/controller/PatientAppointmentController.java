
package com.rahul.medicare.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.rahul.medicare.dto.AppointmentResponse;
import com.rahul.medicare.dto.PatientAppointmentRequest;
import com.rahul.medicare.service.AppointmentService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/patient/appointments")
public class PatientAppointmentController {

	private final AppointmentService appointmentService;

	public PatientAppointmentController(AppointmentService appointmentService) {
		this.appointmentService = appointmentService;
	}

	@PostMapping
	public ResponseEntity<AppointmentResponse> bookAppointment(@Valid @RequestBody PatientAppointmentRequest request,
			@AuthenticationPrincipal UserDetails userDetails) {

		AppointmentResponse response = appointmentService.createPatientAppointment(userDetails.getUsername(), request);

		return ResponseEntity.status(HttpStatus.CREATED).body(response);
	}
	
	@GetMapping
	public ResponseEntity<List<AppointmentResponse>> getMyAppointments(
	        @AuthenticationPrincipal UserDetails userDetails) {

	    return ResponseEntity.ok(
	            appointmentService.getMyAppointments(
	                    userDetails.getUsername()));
	}
	@PatchMapping("/{id}/cancel")
	public ResponseEntity<AppointmentResponse> cancelMyAppointment(
	        @PathVariable Long id,
	        @AuthenticationPrincipal UserDetails userDetails) {

	    return ResponseEntity.ok(
	            appointmentService.cancelMyAppointment(
	                    id, userDetails.getUsername()));
	}
}