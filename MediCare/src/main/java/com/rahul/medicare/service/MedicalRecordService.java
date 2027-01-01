
package com.rahul.medicare.service;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.rahul.medicare.dto.MedicalRecordRequest;
import com.rahul.medicare.dto.MedicalRecordResponse;
import com.rahul.medicare.entity.MedicalRecord;
import com.rahul.medicare.entity.PatientProfile;
import com.rahul.medicare.entity.DoctorProfile;
import com.rahul.medicare.repository.MedicalRecordRepository;
import com.rahul.medicare.repository.PatientProfileRepository;
import com.rahul.medicare.repository.DoctorProfileRepository;

@Service
public class MedicalRecordService {

    private final MedicalRecordRepository medicalRecordRepository;
    private final PatientProfileRepository patientProfileRepository;
    private final DoctorProfileRepository doctorProfileRepository;

    public MedicalRecordService(
            MedicalRecordRepository medicalRecordRepository,
            PatientProfileRepository patientProfileRepository,
            DoctorProfileRepository doctorProfileRepository) {

        this.medicalRecordRepository = medicalRecordRepository;
        this.patientProfileRepository = patientProfileRepository;
        this.doctorProfileRepository = doctorProfileRepository;
    }

    @Transactional
    public MedicalRecordResponse createMedicalRecord(
            MedicalRecordRequest request) {

        PatientProfile patient = patientProfileRepository
                .findById(request.getPatientId())
                .orElseThrow(() ->
                    new RuntimeException("Patient not found"));

        if (!patient.isActive()) {
            throw new RuntimeException("Patient is inactive");
        }

        DoctorProfile doctor = doctorProfileRepository
                .findById(request.getDoctorId())
                .orElseThrow(() ->
                    new RuntimeException("Doctor not found"));

        if (!doctor.isAvailable()) {
            throw new RuntimeException("Doctor is unavailable");
        }

        MedicalRecord record = new MedicalRecord();

        record.setPatient(patient);
        record.setDoctor(doctor);
        record.setDiagnosis(request.getDiagnosis());
        record.setSymptoms(request.getSymptoms());
        record.setTreatmentNotes(request.getTreatmentNotes());
        record.setPrescription(request.getPrescription());

        MedicalRecord savedRecord =
                medicalRecordRepository.save(record);

        return convertToResponse(savedRecord);
    }

    @Transactional(readOnly = true)
    public List<MedicalRecordResponse> getAllMedicalRecords() {

        return medicalRecordRepository.findAll()
                .stream()
                .map(this::convertToResponse)
                .toList();
    }

    @Transactional(readOnly = true)
    public MedicalRecordResponse getMedicalRecordById(Long id) {

        MedicalRecord record = medicalRecordRepository
                .findById(id)
                .orElseThrow(() ->
                    new RuntimeException("Medical record not found"));

        return convertToResponse(record);
    }

    @Transactional(readOnly = true)
    public List<MedicalRecordResponse> getRecordsByPatientId(
            Long patientId) {

        return medicalRecordRepository.findByPatientId(patientId)
                .stream()
                .map(this::convertToResponse)
                .toList();
    }

    private MedicalRecordResponse convertToResponse(
            MedicalRecord record) {

        return new MedicalRecordResponse(
                record.getId(),
                record.getPatient().getId(),
                record.getPatient().getUser().getFullName(),
                record.getDoctor().getId(),
                record.getDoctor().getUser().getFullName(),
                record.getDiagnosis(),
                record.getSymptoms(),
                record.getTreatmentNotes(),
                record.getPrescription(),
                record.getCreatedAt()
        );
    }
}
