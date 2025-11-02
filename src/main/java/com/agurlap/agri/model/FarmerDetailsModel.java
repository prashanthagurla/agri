package com.agurlap.agri.model;

import com.agurlap.agri.enums.MaritalStatusEnum;
import jakarta.persistence.*;

import java.time.LocalDate;
import java.util.UUID;

@Entity
public class FarmerDetailsModel {
    @Id
    private String id;

    private String alternativePhone;

    private LocalDate dateOfBirth;

    private String fatherName;

    private String educationLevel;

    @OneToOne
    @JoinColumn(name = "farmer_id")
    private MasterFarmerModel farmer;

    @Enumerated(EnumType.STRING)
    private MaritalStatusEnum maritalStatus;

    @PrePersist
    public void prePersist(){
        if (this.id == null){
            this.id = UUID.randomUUID().toString().replace("-","").substring(0,6);
        }
    }

    public FarmerDetailsModel() {
    }

    public FarmerDetailsModel(String id, String alternativePhone, LocalDate dateOfBirth, String fatherName, MaritalStatusEnum maritalStatus) {
        this.id = id;
        this.alternativePhone = alternativePhone;
        this.dateOfBirth = dateOfBirth;
        this.fatherName = fatherName;
        this.maritalStatus = maritalStatus;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getAlternativePhone() {
        return alternativePhone;
    }

    public void setAlternativePhone(String alternativePhone) {
        this.alternativePhone = alternativePhone;
    }

    public LocalDate getDateOfBirth() {
        return dateOfBirth;
    }

    public void setDateOfBirth(LocalDate dateOfBirth) {
        this.dateOfBirth = dateOfBirth;
    }

    public String getFatherName() {
        return fatherName;
    }

    public void setFatherName(String fatherName) {
        this.fatherName = fatherName;
    }

    public MaritalStatusEnum getMaritalStatus() {
        return maritalStatus;
    }

    public void setMaritalStatus(MaritalStatusEnum maritalStatus) {
        this.maritalStatus = maritalStatus;
    }
}
