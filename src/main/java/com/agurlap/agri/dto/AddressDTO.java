package com.agurlap.agri.dto;

public class AddressDTO {
    private String village;
    private String mandal;
    private String district;
    private String state;
    private String pinCode;

    public AddressDTO() {
    }

    public AddressDTO(String village, String mandal, String district, String state, String pinCode) {
        this.village = village;
        this.mandal = mandal;
        this.district = district;
        this.state = state;
        this.pinCode = pinCode;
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
