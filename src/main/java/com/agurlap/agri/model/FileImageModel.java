package com.agurlap.agri.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.PrePersist;

import java.util.UUID;

@Entity
public class FileImageModel {
    @Id
    private String id;

    private String name;

    private String type;

    private byte[] imageData;

    @ManyToOne(cascade = {})
    private MasterFarmerModel farmerModel;

    @PrePersist
    public  void prePersist(){
        if (this.id == null){
            this.id = UUID.randomUUID().toString().replace("-","").substring(0,6);

        }

    }


    public FileImageModel() {
    }

    public FileImageModel(String id, String name, String type, byte[] imageData, MasterFarmerModel farmerModel) {
        this.id = id;
        this.name = name;
        this.type = type;
        this.imageData = imageData;
        this.farmerModel = farmerModel;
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

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public byte[] getImageData() {
        return imageData;
    }

    public void setImageData(byte[] imageData) {
        this.imageData = imageData;
    }

    public MasterFarmerModel getFarmerModel() {
        return farmerModel;
    }

    public void setFarmerModel(MasterFarmerModel farmerModel) {
        this.farmerModel = farmerModel;
    }
}
