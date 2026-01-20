
package com.example.demo;

import java.time.LocalDateTime;

public class Appointment {

    private Long id;
    private Long patientId;
    private String facilityCode;
    private Long providerId;
    private LocalDateTime appointmentDate;
    private String status; // e.g., SCHEDULED, COMPLETED, CANCELLED

    public Appointment() {
    }

    public Appointment(Long id, Long patientId, String facilityCode, Long providerId, LocalDateTime appointmentDate, String status) {
        this.id = id;
        this.patientId = patientId;
        this.facilityCode = facilityCode;
        this.providerId = providerId;
        this.appointmentDate = appointmentDate;
        this.status = status;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getPatientId() {
        return patientId;
    }

    public void setPatientId(Long patientId) {
        this.patientId = patientId;
    }

    public String getFacilityCode() {
        return facilityCode;
    }

    public void setFacilityCode(String facilityCode) {
        this.facilityCode = facilityCode;
    }

    public Long getProviderId() {
        return providerId;
    }

    public void setProviderId(Long providerId) {
        this.providerId = providerId;
    }

    public LocalDateTime getAppointmentDate() {
        return appointmentDate;
    }

    public void setAppointmentDate(LocalDateTime appointmentDate) {
        this.appointmentDate = appointmentDate;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    @Override
    public String toString() {
        return "Appointment{" +
                "id=" + id +
                ", patientId=" + patientId +
                ", facilityCode='" + facilityCode + "'" +
                ", providerId=" + providerId +
                ", appointmentDate=" + appointmentDate +
                ", status='" + status + "'" +
                '}';
    }
}
