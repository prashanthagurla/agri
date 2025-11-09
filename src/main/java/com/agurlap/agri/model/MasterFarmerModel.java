package com.agurlap.agri.model;

import com.agurlap.agri.enums.FarmerTypeEnum;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;

import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

@Entity
public class MasterFarmerModel {
    @Id
    private String id;

    @NotNull
    private String farmerName;

    @NotNull
    private LocalDate dateOfBirth;

    private String alternatePhoneNumber;

    private FarmerTypeEnum farmerType;

    private String gender;

    private String aadhaarNumber;

    private String password;

    private String email;

    private String acresOfLand;



    @NotNull
    @Column(unique = true, nullable = false)
    private String contactNumber;

    @OneToOne(mappedBy = "farmer",cascade = CascadeType.ALL,orphanRemoval = true)
    private FarmerDetailsModel farmerDetails;

    @OneToMany(mappedBy = "farmer",cascade = CascadeType.ALL,orphanRemoval = true)
    private List<FarmerLandDetailsModel> landDetails;

    @OneToOne(mappedBy = "farmer",cascade = CascadeType.ALL,orphanRemoval = true)
    private AddressModel farmerAddress;

    @OneToMany(mappedBy = "farmer",cascade = CascadeType.ALL,orphanRemoval = true)
    private List<CropDetailsModel> cropDetails;

    @PrePersist
    public void prePersist(){
        if (this.id == null){
            this.id = UUID.randomUUID().toString().replace("-","").substring(0,6);
        }
    }

    public MasterFarmerModel() {

    }

    public MasterFarmerModel(String id, String name, LocalDate dateOfBirth, String alternatePhoneNumber, FarmerTypeEnum farmerType, String gender, String aadhaarNumber, String password, String email, String acresOfLand, String contactNumber, FarmerDetailsModel farmerDetails, List<FarmerLandDetailsModel> landDetails, AddressModel farmerAddress, List<CropDetailsModel> cropDetails) {
        this.id = id;
        this.farmerName = name;
        this.dateOfBirth = dateOfBirth;
        this.alternatePhoneNumber = alternatePhoneNumber;
        this.farmerType = farmerType;
        this.gender = gender;
        this.aadhaarNumber = aadhaarNumber;
        this.password = password;
        this.email = email;
        this.acresOfLand = acresOfLand;
        this.contactNumber = contactNumber;
        this.farmerDetails = farmerDetails;
        this.landDetails = landDetails;
        this.farmerAddress = farmerAddress;
        this.cropDetails = cropDetails;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getFarmerName() {
        return farmerName;
    }

    public void setFarmerName(String farmerName) {
        this.farmerName = farmerName;
    }

    public LocalDate getDateOfBirth() {
        return dateOfBirth;
    }

    public void setDateOfBirth(LocalDate dateOfBirth) {
        this.dateOfBirth = dateOfBirth;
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

    public String getContactNumber() {
        return contactNumber;
    }

    public void setContactNumber(String contactNumber) {
        this.contactNumber = contactNumber;
    }

    public FarmerDetailsModel getFarmerDetails() {
        return farmerDetails;
    }

    public void setFarmerDetails(FarmerDetailsModel farmerDetails) {
        this.farmerDetails = farmerDetails;
    }

    public List<FarmerLandDetailsModel> getLandDetails() {
        return landDetails;
    }

    public void setLandDetails(List<FarmerLandDetailsModel> landDetails) {
        this.landDetails = landDetails;
    }

    public AddressModel getFarmerAddress() {
        return farmerAddress;
    }

    public void setFarmerAddress(AddressModel farmerAddress) {
        this.farmerAddress = farmerAddress;
    }

    public List<CropDetailsModel> getCropDetails() {
        return cropDetails;
    }

    public void setCropDetails(List<CropDetailsModel> cropDetails) {
        this.cropDetails = cropDetails;
    }
}
