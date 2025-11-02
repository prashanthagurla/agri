package com.agurlap.agri.model;

import com.agurlap.agri.enums.LandTypeEnum;
import jakarta.persistence.*;

@Entity
public class FarmerLandDetailsModel {
    @Id
    private String id;

    private String surveyNumber;

    private Double numberOfAcers;

    @Enumerated(EnumType.STRING)
    private LandTypeEnum soilType;

    private String irrigationType;






    @ManyToOne
    @JoinColumn(name = "farmer_id")
    private MasterFarmerModel farmer;

    public FarmerLandDetailsModel() {
    }

    public FarmerLandDetailsModel(String id, String surveyNumber, Double numberOfAcers, LandTypeEnum soilType, MasterFarmerModel farmer) {
        this.id = id;
        this.surveyNumber = surveyNumber;
        this.numberOfAcers = numberOfAcers;
        this.soilType = soilType;
        this.farmer = farmer;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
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

    public LandTypeEnum getSoilType() {
        return soilType;
    }

    public void setSoilType(LandTypeEnum soilType) {
        this.soilType = soilType;
    }

    public MasterFarmerModel getFarmer() {
        return farmer;
    }

    public void setFarmer(MasterFarmerModel farmer) {
        this.farmer = farmer;
    }
}
