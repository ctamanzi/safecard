
package com.example.demo;

public class Facility {

    private Long id;
    private String facilityCode;
    private String name;
    private String district;

    public Facility() {
    }

    public Facility(Long id, String facilityCode, String name, String district) {
        this.id = id;
        this.facilityCode = facilityCode;
        this.name = name;
        this.district = district;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getFacilityCode() {
        return facilityCode;
    }

    public void setFacilityCode(String facilityCode) {
        this.facilityCode = facilityCode;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDistrict() {
        return district;
    }

    public void setDistrict(String district) {
        this.district = district;
    }

    @Override
    public String toString() {
        return "Facility{" +
                "id=" + id +
                ", facilityCode='" + facilityCode + "'" +
                ", name='" + name + "'" +
                ", district='" + district + "'" +
                '}';
    }
}
