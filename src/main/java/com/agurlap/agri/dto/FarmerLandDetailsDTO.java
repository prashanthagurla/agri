package com.agurlap.agri.dto;

public class FarmerLandDetailsDTO {

    private String surveyNumber;
    private Double numberOfAcers;
    private String landType;
    private String irrigationType;
    private String soilType;
    private String location;

    public FarmerLandDetailsDTO() {
    }

    public FarmerLandDetailsDTO(String surveyNumber, Double numberOfAcers, String landType, String irrigationType, String soilType, String location) {
        this.surveyNumber = surveyNumber;
        this.numberOfAcers = numberOfAcers;
        this.landType = landType;
        this.irrigationType = irrigationType;
        this.soilType = soilType;
        this.location = location;
    }

    public String getSurveyNumber() {
        return surveyNumber;
    }

    public void setSurveyNumber(String surveyNumber) {
        this.surveyNumber = surveyNumber;
    }

    public Double getNumberOfAcers() {
        return numberOfAcers;
    }

    public void setNumberOfAcers(Double numberOfAcers) {
        this.numberOfAcers = numberOfAcers;
    }

    public String getLandType() {
        return landType;
    }

    public void setLandType(String landType) {
        this.landType = landType;
    }

    public String getIrrigationType() {
        return irrigationType;
    }

    public void setIrrigationType(String irrigationType) {
        this.irrigationType = irrigationType;
    }

    public String getSoilType() {
        return soilType;
    }

    public void setSoilType(String soilType) {
        this.soilType = soilType;
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }
}
