package com.agurlap.agri.model;

import com.agurlap.agri.enums.AddressTypeEnum;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;

import java.util.UUID;

@Entity
public class AddressModel {
    @Id
    private String id;

    @NotNull
    private String state;

    @NotNull
    private String district;

    @NotNull
    private String mandal;

    @NotNull
    private String village;

    private String landMark;

    @Enumerated(EnumType.STRING)
    private AddressTypeEnum addressType;

    @OneToOne
    @JoinColumn(name = "farmer_id")
    private MasterFarmerModel farmer;


    @PrePersist
    public  void prePersist(){
        if (this.id == null){
            this.id = UUID.randomUUID().toString().replace("-","").substring(0,6);

        }

    }

    public AddressModel() {

    }

    public AddressModel(String id, String state, String district, String mandal, String village, String landMark, AddressTypeEnum addressType, MasterFarmerModel farmer) {
        this.id = id;
        this.state = state;
        this.district = district;
        this.mandal = mandal;
        this.village = village;
        this.landMark = landMark;
        this.addressType = addressType;
        this.farmer = farmer;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getState() {
        return state;
    }

    public void setState(String state) {
        this.state = state;
    }

    public String getDistrict() {
        return district;
    }

    public void setDistrict(String district) {
        this.district = district;
    }

    public String getMandal() {
        return mandal;
    }

    public void setMandal(String mandal) {
        this.mandal = mandal;
    }

    public String getVillage() {
        return village;
    }

    public void setVillage(String village) {
        this.village = village;
    }

    public String getLandMark() {
        return landMark;
    }

    public void setLandMark(String landMark) {
        this.landMark = landMark;
    }

    public AddressTypeEnum getAddressType() {
        return addressType;
    }

    public void setAddressType(AddressTypeEnum addressType) {
        this.addressType = addressType;
    }

    public MasterFarmerModel getFarmer() {
        return farmer;
    }

    public void setFarmer(MasterFarmerModel farmer) {
        this.farmer = farmer;
    }
}
