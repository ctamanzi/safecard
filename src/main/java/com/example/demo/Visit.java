
package com.example.demo;

import java.time.LocalDate;

public class Visit {

    private Long id;
    private Long patientId;
    private String facilityCode;
    private Long providerId;
    private String diagnosis;
    private String visitNotes;
    private LocalDate visitDate;

    public Visit() {
    }

    public Visit(Long id, Long patientId, String facilityCode, Long providerId, String diagnosis, String visitNotes, LocalDate visitDate) {
        this.id = id;
        this.patientId = patientId;
        this.facilityCode = facilityCode;
        this.providerId = providerId;
        this.diagnosis = diagnosis;
        this.visitNotes = visitNotes;
        this.visitDate = visitDate;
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

    public String getDiagnosis() {
        return diagnosis;
    }

    public void setDiagnosis(String diagnosis) {
        this.diagnosis = diagnosis;
    }

    public String getVisitNotes() {
        return visitNotes;
    }

    public void setVisitNotes(String visitNotes) {
        this.visitNotes = visitNotes;
    }

    public LocalDate getVisitDate() {
        return visitDate;
    }

    public void setVisitDate(LocalDate visitDate) {
        this.visitDate = visitDate;
    }

    @Override
    public String toString() {
        return "Visit{" +
                "id=" + id +
                ", patientId=" + patientId +
                ", facilityCode='" + facilityCode + "'" +
                ", providerId=" + providerId +
                ", diagnosis='" + diagnosis + "'" +
                ", visitNotes='" + visitNotes + "'" +
                ", visitDate=" + visitDate +
                '}';
    }
}
