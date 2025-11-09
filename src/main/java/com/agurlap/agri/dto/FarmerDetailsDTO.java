package com.agurlap.agri.dto;

import org.springframework.web.multipart.MultipartFile;

import java.time.LocalDate;

public class FarmerDetailsDTO {
    private String alternativePhone;
    private LocalDate dateOfBirth;
    private String fatherName;
    private String educationLevel;
    private String occupation;
    private String maritalStatus;
    private String aadhaar;
    private AddressDTO addressDTO;

    public FarmerDetailsDTO() {
    }

    public FarmerDetailsDTO(String alternativePhone, LocalDate dateOfBirth, String fatherName, String educationLevel, String occupation, String maritalStatus) {
        this.alternativePhone = alternativePhone;
        this.dateOfBirth = dateOfBirth;
        this.fatherName = fatherName;
        this.educationLevel = educationLevel;
        this.occupation = occupation;
        this.maritalStatus = maritalStatus;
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

    public String getEducationLevel() {
        return educationLevel;
    }

    public void setEducationLevel(String educationLevel) {
        this.educationLevel = educationLevel;
    }

    public String getOccupation() {
        return occupation;
    }

    public void setOccupation(String occupation) {
        this.occupation = occupation;
    }

    public String getMaritalStatus() {
        return maritalStatus;
    }

    public void setMaritalStatus(String maritalStatus) {
        this.maritalStatus = maritalStatus;
    }
}
