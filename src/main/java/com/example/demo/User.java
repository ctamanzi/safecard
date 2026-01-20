
package com.example.demo;

public class User {

    private Long id;
    private String username;
    private String passwordHash;
    private String role; // Ideally, this would be an Enum (e.g., Role.SYSTEM_ADMIN)
    private Long facilityId;

    public User() {
    }

    public User(Long id, String username, String passwordHash, String role, Long facilityId) {
        this.id = id;
        this.username = username;
        this.passwordHash = passwordHash;
        this.role = role;
        this.facilityId = facilityId;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPasswordHash() {
        return passwordHash;
    }

    public void setPasswordHash(String passwordHash) {
        this.passwordHash = passwordHash;
    }

    public String getRole() {
        return role;
    }

    public void setRole(String role) {
        this.role = role;
    }

    public Long getFacilityId() {
        return facilityId;
    }

    public void setFacilityId(Long facilityId) {
        this.facilityId = facilityId;
    }

    @Override
    public String toString() {
        return "User{" +
                "id=" + id +
                ", username='" + username + "'" +
                ", role='" + role + "'" +
                ", facilityId=" + facilityId +
                '}';
    }
}
