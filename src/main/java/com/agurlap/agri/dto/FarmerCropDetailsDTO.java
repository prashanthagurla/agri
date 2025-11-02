package com.agurlap.agri.dto;

public class FarmerCropDetailsDTO {
    private String cropName;
    private String cropDuration;
    private String cropStartTime;
    private String cropEndTime;
    private Double expectedYield;
    private Double sellingPrice;

    public FarmerCropDetailsDTO() {
    }

    public FarmerCropDetailsDTO(String cropName, String cropDuration, String cropStartTime, String cropEndTime, Double expectedYield, Double sellingPrice) {
        this.cropName = cropName;
        this.cropDuration = cropDuration;
        this.cropStartTime = cropStartTime;
        this.cropEndTime = cropEndTime;
        this.expectedYield = expectedYield;
        this.sellingPrice = sellingPrice;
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
}
