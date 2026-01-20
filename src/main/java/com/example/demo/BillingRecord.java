
package com.example.demo;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public class BillingRecord {

    private Long id;
    private Long patientId;
    private String facilityCode;
    private BigDecimal amount;
    private String description;
    private String paymentStatus; // e.g., PENDING, PAID
    private LocalDateTime createdAt;

    public BillingRecord() {
    }

    public BillingRecord(Long id, Long patientId, String facilityCode, BigDecimal amount, String description, String paymentStatus, LocalDateTime createdAt) {
        this.id = id;
        this.patientId = patientId;
        this.facilityCode = facilityCode;
        this.amount = amount;
        this.description = description;
        this.paymentStatus = paymentStatus;
        this.createdAt = createdAt;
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

    public BigDecimal getAmount() {
        return amount;
    }

    public void setAmount(BigDecimal amount) {
        this.amount = amount;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getPaymentStatus() {
        return paymentStatus;
    }

    public void setPaymentStatus(String paymentStatus) {
        this.paymentStatus = paymentStatus;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    @Override
    public String toString() {
        return "BillingRecord{" +
                "id=" + id +
                ", patientId=" + patientId +
                ", facilityCode='" + facilityCode + "'" +
                ", amount=" + amount +
                ", description='" + description + "'" +
                ", paymentStatus='" + paymentStatus + "'" +
                ", createdAt=" + createdAt +
                '}';
    }
}
