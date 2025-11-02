package com.agurlap.agri.dto;



import java.time.LocalDate;
import java.util.List;

public class FarmerRequestDTO {
    private String name;
    private LocalDate dateOfBirth;
    private String contactNumber;
    private String gender;
    private String aadhaarNumber;

    private FarmerDetailsDTO farmerDetails;
    private AddressDTO farmerAddress;
    private List<FarmerLandDetailsDTO> landDetails;
    private List<FarmerCropDetailsDTO> cropDetails;

    public FarmerRequestDTO() {
    }

    public FarmerRequestDTO(String name, LocalDate dateOfBirth, String contactNumber, String gender, String aadhaarNumber, FarmerDetailsDTO farmerDetails, AddressDTO farmerAddress, List<FarmerLandDetailsDTO> landDetails, List<FarmerCropDetailsDTO> cropDetails) {
        this.name = name;
        this.dateOfBirth = dateOfBirth;
        this.contactNumber = contactNumber;
        this.gender = gender;
        this.aadhaarNumber = aadhaarNumber;
        this.farmerDetails = farmerDetails;
        this.farmerAddress = farmerAddress;
        this.landDetails = landDetails;
        this.cropDetails = cropDetails;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public LocalDate getDateOfBirth() {
        return dateOfBirth;
    }

    public void setDateOfBirth(LocalDate dateOfBirth) {
        this.dateOfBirth = dateOfBirth;
    }

    public String getContactNumber() {
        return contactNumber;
    }

    public void setContactNumber(String contactNumber) {
        this.contactNumber = contactNumber;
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

    public FarmerDetailsDTO getFarmerDetails() {
        return farmerDetails;
    }

    public void setFarmerDetails(FarmerDetailsDTO farmerDetails) {
        this.farmerDetails = farmerDetails;
    }

    public AddressDTO getFarmerAddress() {
        return farmerAddress;
    }

    public void setFarmerAddress(AddressDTO farmerAddress) {
        this.farmerAddress = farmerAddress;
    }

    public List<FarmerLandDetailsDTO> getLandDetails() {
        return landDetails;
    }

    public void setLandDetails(List<FarmerLandDetailsDTO> landDetails) {
        this.landDetails = landDetails;
    }

    public List<FarmerCropDetailsDTO> getCropDetails() {
        return cropDetails;
    }

    public void setCropDetails(List<FarmerCropDetailsDTO> cropDetails) {
        this.cropDetails = cropDetails;
    }
}
