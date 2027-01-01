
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

import com.rahul.medicare.dto.AppointmentRequest;
import com.rahul.medicare.dto.AppointmentResponse;
import com.rahul.medicare.dto.AppointmentStatusRequest;
import com.rahul.medicare.service.AppointmentService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/admin/appointments")
public class AppointmentController {

	private final AppointmentService appointmentService;

	public AppointmentController(AppointmentService appointmentService) {

		this.appointmentService = appointmentService;
	}

	// Create Appointment
	@PostMapping
	public ResponseEntity<AppointmentResponse> createAppointment(@Valid @RequestBody AppointmentRequest request) {

		AppointmentResponse response = appointmentService.createAppointment(request);

		return ResponseEntity.status(HttpStatus.CREATED).body(response);
	}

	// Get All Appointments
	@GetMapping
	public ResponseEntity<List<AppointmentResponse>> getAllAppointments() {

		return ResponseEntity.ok(appointmentService.getAllAppointments());
	}

	@GetMapping("/patient/{patientId}")
	public ResponseEntity<List<AppointmentResponse>> getAppointmentsByPatientId(@PathVariable Long patientId) {

		return ResponseEntity.ok(appointmentService.getAppointmentsByPatientId(patientId));
	}

	@PatchMapping("/{id}/cancel")
	public ResponseEntity<AppointmentResponse> cancelAppointment(@PathVariable Long id) {

		return ResponseEntity.ok(appointmentService.cancelAppointment(id));
	}

	// Get Appointment By ID
	@GetMapping("/{id}")
	public ResponseEntity<AppointmentResponse> getAppointmentById(@PathVariable Long id) {

		return ResponseEntity.ok(appointmentService.getAppointmentById(id));
	}

	// Update Appointment
	@PutMapping("/{id}")
	public ResponseEntity<AppointmentResponse> updateAppointment(@PathVariable Long id,
			@Valid @RequestBody AppointmentRequest request) {

		return ResponseEntity.ok(appointmentService.updateAppointment(id, request));
	}

	// Update Appointment Status
	@PatchMapping("/{id}/status")
	public ResponseEntity<AppointmentResponse> updateAppointmentStatus(@PathVariable Long id,
			@Valid @RequestBody AppointmentStatusRequest request) {

		return ResponseEntity.ok(appointmentService.updateAppointmentStatus(id, request));
	}
}
