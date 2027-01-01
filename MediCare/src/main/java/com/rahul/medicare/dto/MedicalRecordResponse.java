
package com.rahul.medicare.dto;

import java.time.LocalDateTime;

public class MedicalRecordResponse {

    private Long id;
    private Long patientId;
    private String patientName;
    private Long doctorId;
    private String doctorName;
    private String diagnosis;
    private String symptoms;
    private String treatmentNotes;
    private String prescription;
    private LocalDateTime createdAt;

    public MedicalRecordResponse() {}

    public MedicalRecordResponse(
            Long id,
            Long patientId,
            String patientName,
            Long doctorId,
            String doctorName,
            String diagnosis,
            String symptoms,
            String treatmentNotes,
            String prescription,
            LocalDateTime createdAt) {

        this.id = id;
        this.patientId = patientId;
        this.patientName = patientName;
        this.doctorId = doctorId;
        this.doctorName = doctorName;
        this.diagnosis = diagnosis;
        this.symptoms = symptoms;
        this.treatmentNotes = treatmentNotes;
        this.prescription = prescription;
        this.createdAt = createdAt;
    }

    public Long getId() { return id; }
    public Long getPatientId() { return patientId; }
    public String getPatientName() { return patientName; }
    public Long getDoctorId() { return doctorId; }
    public String getDoctorName() { return doctorName; }
    public String getDiagnosis() { return diagnosis; }
    public String getSymptoms() { return symptoms; }
    public String getTreatmentNotes() { return treatmentNotes; }
    public String getPrescription() { return prescription; }
    public LocalDateTime getCreatedAt() { return createdAt; }
}
