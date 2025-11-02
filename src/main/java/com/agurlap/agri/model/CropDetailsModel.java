package com.agurlap.agri.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;

@Entity
public class CropDetailsModel {

    @Id
    private String id;

    private String cropName;

    private String cropDuration;

    private String cropStartTime;

    private String cropEndTime;

    private Double expectedYield;

    private Double sellingPrice;


    @ManyToOne
    @JoinColumn(name = "farmer_id")
    private MasterFarmerModel farmer;

    public CropDetailsModel() {
    }

    public CropDetailsModel(String id, String cropName, String cropDuration, String cropStartTime, String cropEndTime, Double expectedYield, Double sellingPrice, MasterFarmerModel farmer) {
        this.id = id;
        this.cropName = cropName;
        this.cropDuration = cropDuration;
        this.cropStartTime = cropStartTime;
        this.cropEndTime = cropEndTime;
        this.expectedYield = expectedYield;
        this.sellingPrice = sellingPrice;
        this.farmer = farmer;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getCropName() {
        return cropName;
    }

    public void setCropName(String cropName) {
        this.cropName = cropName;
    }

    public String getCropDuration() {
        return cropDuration;
    }

    public void setCropDuration(String cropDuration) {
        this.cropDuration = cropDuration;
    }

    public String getCropStartTime() {
        return cropStartTime;
    }

    public void setCropStartTime(String cropStartTime) {
        this.cropStartTime = cropStartTime;
    }

    public String getCropEndTime() {
        return cropEndTime;
    }

    public void setCropEndTime(String cropEndTime) {
        this.cropEndTime = cropEndTime;
    }

    public Double getExpectedYield() {
        return expectedYield;
    }

    public void setExpectedYield(Double expectedYield) {
        this.expectedYield = expectedYield;
    }

    public Double getSellingPrice() {
        return sellingPrice;
    }

    public void setSellingPrice(Double sellingPrice) {
        this.sellingPrice = sellingPrice;
    }

    public MasterFarmerModel getFarmer() {
        return farmer;
    }

    public void setFarmer(MasterFarmerModel farmer) {
        this.farmer = farmer;
    }
}
