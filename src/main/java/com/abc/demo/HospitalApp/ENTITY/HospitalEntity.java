package com.abc.demo.HospitalApp.ENTITY;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "hospital")
public class HospitalEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int hospitalId;

    private String hospitalName;

    private String hospitalLocation;

    // Default Constructor
    public HospitalEntity() {
        super();
    }

    // Parameterized Constructor
    public HospitalEntity(int hospitalId,
                          String hospitalName,
                          String hospitalLocation) {
        super();
        this.hospitalId = hospitalId;
        this.hospitalName = hospitalName;
        this.hospitalLocation = hospitalLocation;
    }

    // Getters and Setters

    public int getHospitalId() {
        return hospitalId;
    }

    public void setHospitalId(int hospitalId) {
        this.hospitalId = hospitalId;
    }

    public String getHospitalName() {
        return hospitalName;
    }

    public void setHospitalName(String hospitalName) {
        this.hospitalName = hospitalName;
    }

    public String getHospitalLocation() {
        return hospitalLocation;
    }

    public void setHospitalLocation(String hospitalLocation) {
        this.hospitalLocation = hospitalLocation;
    }

    @Override
    public String toString() {
        return "HospitalEntity [hospitalId=" + hospitalId
                + ", hospitalName=" + hospitalName
                + ", hospitalLocation=" + hospitalLocation + "]";
    }
}