
package com.example.demo;

import java.time.LocalDate;
import java.time.LocalDateTime;

public class PatientClinicalSummary {

    private Long id;
    private Long patientId;
    private String allergies;
    private String chronicConditions;
    private String lastDiagnosis;
    private String lastVisitDescription;
    private LocalDate lastVisitDate;
    private LocalDateTime lastUpdate;
    private String facilityCode;

    public PatientClinicalSummary() {
    }

    public PatientClinicalSummary(Long id, Long patientId, String allergies, String chronicConditions, String lastDiagnosis, String lastVisitDescription, LocalDate lastVisitDate, LocalDateTime lastUpdate, String facilityCode) {
        this.id = id;
        this.patientId = patientId;
        this.allergies = allergies;
        this.chronicConditions = chronicConditions;
        this.lastDiagnosis = lastDiagnosis;
        this.lastVisitDescription = lastVisitDescription;
        this.lastVisitDate = lastVisitDate;
        this.lastUpdate = lastUpdate;
        this.facilityCode = facilityCode;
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

    public String getAllergies() {
        return allergies;
    }

    public void setAllergies(String allergies) {
        this.allergies = allergies;
    }

    public String getChronicConditions() {
        return chronicConditions;
    }

    public void setChronicConditions(String chronicConditions) {
        this.chronicConditions = chronicConditions;
    }

    public String getLastDiagnosis() {
        return lastDiagnosis;
    }

    public void setLastDiagnosis(String lastDiagnosis) {
        this.lastDiagnosis = lastDiagnosis;
    }

    public String getLastVisitDescription() {
        return lastVisitDescription;
    }

    public void setLastVisitDescription(String lastVisitDescription) {
        this.lastVisitDescription = lastVisitDescription;
    }

    public LocalDate getLastVisitDate() {
        return lastVisitDate;
    }

    public void setLastVisitDate(LocalDate lastVisitDate) {
        this.lastVisitDate = lastVisitDate;
    }

    public LocalDateTime getLastUpdate() {
        return lastUpdate;
    }

    public void setLastUpdate(LocalDateTime lastUpdate) {
        this.lastUpdate = lastUpdate;
    }

    public String getFacilityCode() {
        return facilityCode;
    }

    public void setFacilityCode(String facilityCode) {
        this.facilityCode = facilityCode;
    }

    @Override
    public String toString() {
        return "PatientClinicalSummary{" +
                "id=" + id +
                ", patientId=" + patientId +
                ", allergies='" + allergies + "'" +
                ", chronicConditions='" + chronicConditions + "'" +
                ", lastDiagnosis='" + lastDiagnosis + "'" +
                ", lastVisitDescription='" + lastVisitDescription + "'" +
                ", lastVisitDate=" + lastVisitDate +
                ", lastUpdate=" + lastUpdate +
                ", facilityCode='" + facilityCode + "'" +
                '}';
    }
}
