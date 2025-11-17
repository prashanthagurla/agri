package com.agurlap.agri.dto;

import com.agurlap.agri.enums.AddressTypeEnum;

public class AddressDTO {
    private AddressTypeEnum addressType;
    private String village;
    private String mandal;
    private String district;
    private String state;
    private String pinCode;

    public AddressDTO() {
    }

    public AddressDTO(AddressTypeEnum addressType, String village, String mandal, String district, String state, String pinCode) {
        this.addressType = addressType;
        this.village = village;
        this.mandal = mandal;
        this.district = district;
        this.state = state;
        this.pinCode = pinCode;
    }

    public AddressTypeEnum getAddressType() {
        return addressType;
    }

    public void setAddressType(AddressTypeEnum addressType) {
        this.addressType = addressType;
    }

    public String getVillage() {
        return village;
    }

    public void setVillage(String village) {
        this.village = village;
    }

    public String getMandal() {
        return mandal;
    }

    public void setMandal(String mandal) {
        this.mandal = mandal;
    }

    public String getDistrict() {
        return district;
    }

    public void setDistrict(String district) {
        this.district = district;
    }

    public String getState() {
        return state;
    }

    public void setState(String state) {
        this.state = state;
    }

    public String getPinCode() {
        return pinCode;
    }

    public void setPinCode(String pinCode) {
        this.pinCode = pinCode;
    }
}
