package com.agurlap.agri.enums;

public enum StatusEnum {
    CREATED("Created Successfully"),
    OTPGF("OTP Generation Failed"),
    OTPGS("OTP Generated Successfully"),
    PNCBN("Phone number cannot be null or empty"),
    INVALID("Invalid phone number or email"),
    CNCBN("Contact cannot be null"),
    OTPCBN("OTP cannot be null"),
    OTPVS("OTP validation successful"),
    OTPVU("OTP validation unsuccessful"),
    OTPEXP("OTP Expired"),
    EMCBN("Email cannot be null"),
    OAE("OTP Attempts Exceeded"),
    NVOTP("No Valid OTP"),
    IEF("Invalid Email Format"),
    IF("Invalid Format"),
    EVS("Email verified successfully"),
    EVU("Email verification unsuccessful"),
    OTPEXEEDED("OTP'S EXCEEDED");



    private final String message;

    StatusEnum(String message) {
        this.message = message;
    }
    public String code(){
        return this.name();
    }

}
