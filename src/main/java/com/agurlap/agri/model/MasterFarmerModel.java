package com.agurlap.agri.model;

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
    private String name;

    @NotNull
    private LocalDate dateOfBirth;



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

    public MasterFarmerModel(String id, String name, LocalDate dateOfBirth, String contactNumber, FarmerDetailsModel farmerDetails, List<FarmerLandDetailsModel> landDetails, AddressModel farmerAddress, List<CropDetailsModel> cropDetails) {
        this.id = id;
        this.name = name;
        this.dateOfBirth = dateOfBirth;
        this.contactNumber = contactNumber;
        this.farmerDetails = farmerDetails;
        this.landDetails = landDetails;
        this.farmerAddress = farmerAddress;
        this.cropDetails = cropDetails;
    }

    public MasterFarmerModel() {
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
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
