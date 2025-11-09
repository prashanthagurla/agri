package com.agurlap.agri.dto;



import com.agurlap.agri.enums.FarmerTypeEnum;

import java.time.LocalDate;
import java.time.LocalDateTime;

public class AddFarmerDTO {
    private String farmerId;
    private String farmerName;
    private String phoneNumber;
    private String alternatePhoneNumber;
    private FarmerTypeEnum farmerType;
    private String gender;
    private String aadhaarNumber;
    private String password;
    private LocalDate dateOfBirth;
    private String email;
    private String acresOfLand;
    private FarmerDetailsDTO farmerDetails;
    private String educationLevel;
    private String maritalStatus;
    private AddressDTO addressDTO;

    public AddFarmerDTO() {
    }

    public AddFarmerDTO(String farmerId, String farmerName, String phoneNumber, String alternatePhoneNumber, FarmerTypeEnum farmerType, String gender, String aadhaarNumber, String password, LocalDate dateOfBirth, String email, String acresOfLand, FarmerDetailsDTO farmerDetails, String educationLevel, String maritalStatus, AddressDTO addressDTO) {
        this.farmerId = farmerId;
        this.farmerName = farmerName;
        this.phoneNumber = phoneNumber;
        this.alternatePhoneNumber = alternatePhoneNumber;
        this.farmerType = farmerType;
        this.gender = gender;
        this.aadhaarNumber = aadhaarNumber;
        this.password = password;
        this.dateOfBirth = dateOfBirth;
        this.email = email;
        this.acresOfLand = acresOfLand;
        this.farmerDetails = farmerDetails;
        this.educationLevel = educationLevel;
        this.maritalStatus = maritalStatus;
        this.addressDTO = addressDTO;
    }

    public String getFarmerId() {
        return farmerId;
    }

    public void setFarmerId(String farmerId) {
        this.farmerId = farmerId;
    }

    public String getFarmerName() {
        return farmerName;
    }

    public void setFarmerName(String farmerName) {
        this.farmerName = farmerName;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public String getAlternatePhoneNumber() {
        return alternatePhoneNumber;
    }

    public void setAlternatePhoneNumber(String alternatePhoneNumber) {
        this.alternatePhoneNumber = alternatePhoneNumber;
    }

    public FarmerTypeEnum getFarmerType() {
        return farmerType;
    }

    public void setFarmerType(FarmerTypeEnum farmerType) {
        this.farmerType = farmerType;
    }

    public String getGender() {
        return gender;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }

    public String getAadhaarNumber() {
        return aadhaarNumber;
    }

    public void setAadhaarNumber(String aadhaarNumber) {
        this.aadhaarNumber = aadhaarNumber;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public LocalDate getDateOfBirth() {
        return dateOfBirth;
    }

    public void setDateOfBirth(LocalDate dateOfBirth) {
        this.dateOfBirth = dateOfBirth;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getAcresOfLand() {
        return acresOfLand;
    }

    public void setAcresOfLand(String acresOfLand) {
        this.acresOfLand = acresOfLand;
    }

    public FarmerDetailsDTO getFarmerDetails() {
        return farmerDetails;
    }

    public void setFarmerDetails(FarmerDetailsDTO farmerDetails) {
        this.farmerDetails = farmerDetails;
    }

    public String getEducationLevel() {
        return educationLevel;
    }

    public void setEducationLevel(String educationLevel) {
        this.educationLevel = educationLevel;
    }

    public String getMaritalStatus() {
        return maritalStatus;
    }

    public void setMaritalStatus(String maritalStatus) {
        this.maritalStatus = maritalStatus;
    }

    public AddressDTO getAddressDTO() {
        return addressDTO;
    }

    public void setAddressDTO(AddressDTO addressDTO) {
        this.addressDTO = addressDTO;
    }
}
