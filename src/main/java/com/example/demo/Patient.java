
package com.example.demo;

import java.time.LocalDate;

public class Patient {

    private Long id;
    private String cardId;
    private String nin;
    private String name;
    private LocalDate dob;
    private String gender;
    private String bloodGroup;
    private String phone;
    private String emergencyContactName;
    private String emergencyContactPhone;

    public Patient() {
    }

    public Patient(Long id, String cardId, String nin, String name, LocalDate dob, String gender, String bloodGroup, String phone, String emergencyContactName, String emergencyContactPhone) {
        this.id = id;
        this.cardId = cardId;
        this.nin = nin;
        this.name = name;
        this.dob = dob;
        this.gender = gender;
        this.bloodGroup = bloodGroup;
        this.phone = phone;
        this.emergencyContactName = emergencyContactName;
        this.emergencyContactPhone = emergencyContactPhone;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getCardId() {
        return cardId;
    }

    public void setCardId(String cardId) {
        this.cardId = cardId;
    }

    public String getNin() {
        return nin;
    }

    public void setNin(String nin) {
        this.nin = nin;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public LocalDate getDob() {
        return dob;
    }

    public void setDob(LocalDate dob) {
        this.dob = dob;
    }

    public String getGender() {
        return gender;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }

    public String getBloodGroup() {
        return bloodGroup;
    }

    public void setBloodGroup(String bloodGroup) {
        this.bloodGroup = bloodGroup;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getEmergencyContactName() {
        return emergencyContactName;
    }

    public void setEmergencyContactName(String emergencyContactName) {
        this.emergencyContactName = emergencyContactName;
    }

    public String getEmergencyContactPhone() {
        return emergencyContactPhone;
    }

    public void setEmergencyContactPhone(String emergencyContactPhone) {
        this.emergencyContactPhone = emergencyContactPhone;
    }

    @Override
    public String toString() {
        return "Patient{" +
                "id=" + id +
                ", cardId='" + cardId + "'" +
                ", nin='" + nin + "'" +
                ", name='" + name + "'" +
                ", dob=" + dob +
                ", gender='" + gender + "'" +
                ", bloodGroup='" + bloodGroup + "'" +
                ", phone='" + phone + "'" +
                ", emergencyContactName='" + emergencyContactName + "'" +
                ", emergencyContactPhone='" + emergencyContactPhone + "'" +
                "}";
    }
}
