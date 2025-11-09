package com.agurlap.agri.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;

@Entity
public class FileImageModel {
    @Id
    private String id;

    private String name;

    private String type;

    private byte[] imageData;

    @ManyToOne(cascade = {})
    private MasterFarmerModel farmerModel;
}
