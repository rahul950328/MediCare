
package com.rahul.medicare.service;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.rahul.medicare.dto.AppointmentRequest;
import com.rahul.medicare.dto.AppointmentResponse;
import com.rahul.medicare.dto.AppointmentStatusRequest;
import com.rahul.medicare.dto.PatientAppointmentRequest;
import com.rahul.medicare.entity.Appointment;
import com.rahul.medicare.entity.DoctorProfile;
import com.rahul.medicare.entity.PatientProfile;
import com.rahul.medicare.enums.AppointmentStatus;
import com.rahul.medicare.repository.AppointmentRepository;
import com.rahul.medicare.repository.DoctorProfileRepository;
import com.rahul.medicare.repository.PatientProfileRepository;

@Service
public class AppointmentService {

	private final AppointmentRepository appointmentRepository;
	private final PatientProfileRepository patientProfileRepository;
	private final DoctorProfileRepository doctorProfileRepository;

	public AppointmentService(AppointmentRepository appointmentRepository,
			PatientProfileRepository patientProfileRepository, DoctorProfileRepository doctorProfileRepository) {

		this.appointmentRepository = appointmentRepository;
		this.patientProfileRepository = patientProfileRepository;
		this.doctorProfileRepository = doctorProfileRepository;
	}

	@Transactional
	public AppointmentResponse createAppointment(AppointmentRequest request) {

		PatientProfile patient = patientProfileRepository.findById(request.getPatientId())
				.orElseThrow(() -> new RuntimeException("Patient profile not found"));

		if (!patient.isActive()) {
			throw new IllegalArgumentException("Patient profile is inactive");
		}

		DoctorProfile doctor = doctorProfileRepository.findByIdAndAvailableTrue(request.getDoctorId())
				.orElseThrow(() -> new RuntimeException("Doctor not found or unavailable"));

		if (request.getAppointmentDateTime().isBefore(LocalDateTime.now())) {
			throw new IllegalArgumentException("Appointment date must be in the future");
		}

		Appointment appointment = new Appointment();
		appointment.setPatient(patient);
		appointment.setDoctor(doctor);
		appointment.setAppointmentDateTime(request.getAppointmentDateTime());
		appointment.setReason(request.getReason());
		appointment.setStatus(AppointmentStatus.BOOKED);

		Appointment savedAppointment = appointmentRepository.save(appointment);

		return convertToResponse(savedAppointment);
	}

	@Transactional(readOnly = true)
	public List<AppointmentResponse> getAllAppointments() {

		return appointmentRepository.findAll().stream().map(this::convertToResponse).toList();
	}

	@Transactional(readOnly = true)
	public List<AppointmentResponse> getAppointmentsByPatientId(Long patientId) {

		return appointmentRepository.findByPatientId(patientId).stream().map(this::convertToResponse).toList();
	}

	@Transactional(readOnly = true)
	public List<AppointmentResponse> getMyAppointments(String email) {

		PatientProfile patient = patientProfileRepository.findByUserEmail(email)
				.orElseThrow(() -> new RuntimeException("Patient profile not found"));

		return appointmentRepository.findByPatientId(patient.getId()).stream().map(this::convertToResponse).toList();
	}

	@Transactional(readOnly = true)
	public AppointmentResponse getAppointmentById(Long id) {

		Appointment appointment = appointmentRepository.findById(id)
				.orElseThrow(() -> new RuntimeException("Appointment not found"));

		return convertToResponse(appointment);
	}

	@Transactional
	public AppointmentResponse updateAppointment(Long id, AppointmentRequest request) {

		Appointment appointment = appointmentRepository.findById(id)
				.orElseThrow(() -> new RuntimeException("Appointment not found"));

		if (appointment.getStatus() == AppointmentStatus.CANCELLED
				|| appointment.getStatus() == AppointmentStatus.COMPLETED
				|| appointment.getStatus() == AppointmentStatus.REJECTED) {
			throw new IllegalArgumentException("This appointment cannot be updated");
		}

		PatientProfile patient = patientProfileRepository.findById(request.getPatientId())
				.orElseThrow(() -> new RuntimeException("Patient profile not found"));

		if (!patient.isActive()) {
			throw new IllegalArgumentException("Patient profile is inactive");
		}

		DoctorProfile doctor = doctorProfileRepository.findByIdAndAvailableTrue(request.getDoctorId())
				.orElseThrow(() -> new RuntimeException("Doctor not found or unavailable"));

		if (request.getAppointmentDateTime().isBefore(LocalDateTime.now())) {
			throw new IllegalArgumentException("Appointment date must be in the future");
		}

		appointment.setPatient(patient);
		appointment.setDoctor(doctor);
		appointment.setAppointmentDateTime(request.getAppointmentDateTime());
		appointment.setReason(request.getReason());

		return convertToResponse(appointmentRepository.save(appointment));
	}

	@Transactional
	public AppointmentResponse updateAppointmentStatus(Long id, AppointmentStatusRequest request) {

		Appointment appointment = appointmentRepository.findById(id)
				.orElseThrow(() -> new RuntimeException("Appointment not found"));

		AppointmentStatus newStatus = request.getStatus();

		if (appointment.getStatus() == AppointmentStatus.CANCELLED
				|| appointment.getStatus() == AppointmentStatus.COMPLETED
				|| appointment.getStatus() == AppointmentStatus.REJECTED) {
			throw new IllegalArgumentException("Finalized appointment status cannot be changed");
		}

		appointment.setStatus(newStatus);

		return convertToResponse(appointmentRepository.save(appointment));
	}

	private AppointmentResponse convertToResponse(Appointment appointment) {

		PatientProfile patient = appointment.getPatient();
		DoctorProfile doctor = appointment.getDoctor();

		return new AppointmentResponse(appointment.getId(), patient.getId(), patient.getUser().getFullName(),
				doctor.getId(), doctor.getUser().getFullName(), doctor.getSpecialization(),
				appointment.getAppointmentDateTime(), appointment.getReason(), appointment.getStatus(),
				appointment.getCreatedAt());
	}

	@Transactional
	public AppointmentResponse cancelAppointment(Long id) {

		Appointment appointment = appointmentRepository.findById(id)
				.orElseThrow(() -> new RuntimeException("Appointment not found"));

		if (appointment.getStatus() == AppointmentStatus.COMPLETED
				|| appointment.getStatus() == AppointmentStatus.REJECTED) {
			throw new IllegalArgumentException("Completed or rejected appointment cannot be cancelled");
		}

		if (appointment.getStatus() == AppointmentStatus.CANCELLED) {
			throw new IllegalArgumentException("Appointment is already cancelled");
		}

		appointment.setStatus(AppointmentStatus.CANCELLED);

		return convertToResponse(appointmentRepository.save(appointment));
	}

	@Transactional
	public AppointmentResponse cancelMyAppointment(Long appointmentId, String email) {

		PatientProfile patient = patientProfileRepository.findByUserEmail(email)
				.orElseThrow(() -> new RuntimeException("Patient profile not found"));

		Appointment appointment = appointmentRepository.findByIdAndPatientId(appointmentId, patient.getId())
				.orElseThrow(() -> new RuntimeException("Appointment not found for this patient"));

		if (appointment.getStatus() == AppointmentStatus.CANCELLED) {
			throw new IllegalArgumentException("Appointment is already cancelled");
		}

		if (appointment.getStatus() == AppointmentStatus.COMPLETED
				|| appointment.getStatus() == AppointmentStatus.REJECTED) {
			throw new IllegalArgumentException("Completed or rejected appointment cannot be cancelled");
		}

		appointment.setStatus(AppointmentStatus.CANCELLED);

		return convertToResponse(appointmentRepository.save(appointment));
	}

	@Transactional
	public AppointmentResponse createPatientAppointment(String email, PatientAppointmentRequest request) {

		PatientProfile patient = patientProfileRepository.findByUserEmail(email)
				.orElseThrow(() -> new RuntimeException("Patient profile not found"));

		if (!patient.isActive()) {
			throw new IllegalArgumentException("Patient profile is inactive");
		}

		DoctorProfile doctor = doctorProfileRepository.findByIdAndAvailableTrue(request.getDoctorId())
				.orElseThrow(() -> new RuntimeException("Doctor not found or unavailable"));

		if (request.getAppointmentDateTime().isBefore(LocalDateTime.now())) {
			throw new IllegalArgumentException("Appointment date must be in the future");
		}

		Appointment appointment = new Appointment();

		appointment.setPatient(patient);
		appointment.setDoctor(doctor);
		appointment.setAppointmentDateTime(request.getAppointmentDateTime());
		appointment.setReason(request.getReason());
		appointment.setStatus(AppointmentStatus.BOOKED);

		Appointment savedAppointment = appointmentRepository.save(appointment);

		return convertToResponse(savedAppointment);
	}

}
