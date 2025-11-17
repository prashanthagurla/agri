package com.agurlap.agri.dto;



import com.agurlap.agri.enums.*;
import jakarta.validation.constraints.NotBlank;

import java.time.LocalDate;

public class AddFarmerDTO {
    private String farmerId;

    @NotBlank(message = "Farmer name is required")
    private String farmerName;

    @NotBlank(message = "Phone number is required")
    private String phoneNumber;
    private String alternatePhoneNumber;
    private FarmerTypeEnum farmerType;
    private GenderTypeEnum gender;
    private String aadhaarNumber;

    @NotBlank(message = "Password is required")
    private String password;
    private LocalDate dateOfBirth;
    private String email;
    private String acresOfLand;
    private EducationLevelEnum educationLevel;
    private MaritalStatusEnum maritalStatus;
    private AddressTypeEnum addressType;
    private AddressDTO addressDTO;

    public AddFarmerDTO() {
    }

    public AddFarmerDTO(String farmerId, String farmerName, String phoneNumber, String alternatePhoneNumber, FarmerTypeEnum farmerType, GenderTypeEnum gender, String aadhaarNumber, String password, LocalDate dateOfBirth, String email, String acresOfLand, EducationLevelEnum educationLevel, MaritalStatusEnum maritalStatus, AddressTypeEnum addressType, AddressDTO addressDTO) {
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
        this.educationLevel = educationLevel;
        this.maritalStatus = maritalStatus;
        this.addressType = addressType;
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

    public GenderTypeEnum getGender() {
        return gender;
    }

    public void setGender(GenderTypeEnum gender) {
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

    public EducationLevelEnum getEducationLevel() {
        return educationLevel;
    }

    public void setEducationLevel(EducationLevelEnum educationLevel) {
        this.educationLevel = educationLevel;
    }

    public MaritalStatusEnum getMaritalStatus() {
        return maritalStatus;
    }

    public void setMaritalStatus(MaritalStatusEnum maritalStatus) {
        this.maritalStatus = maritalStatus;
    }

    public AddressTypeEnum getAddressType() {
        return addressType;
    }

    public void setAddressType(AddressTypeEnum addressType) {
        this.addressType = addressType;
    }

    public AddressDTO getAddressDTO() {
        return addressDTO;
    }

    public void setAddressDTO(AddressDTO addressDTO) {
        this.addressDTO = addressDTO;
    }
}
