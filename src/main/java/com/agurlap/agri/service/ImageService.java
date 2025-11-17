package com.agurlap.agri.service;

import com.agurlap.agri.enums.StatusEnum;
import com.agurlap.agri.exceptions.FileException;
import com.agurlap.agri.model.FileImageModel;
import com.agurlap.agri.model.MasterFarmerModel;
import com.agurlap.agri.repository.FileImageRepository;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;

@Service
public class ImageService{

    private FileImageRepository fileImageRepository;

    public ImageService(FileImageRepository fileImageRepository) {
        this.fileImageRepository = fileImageRepository;
    }

    public void saveFarmerFiles(MultipartFile aadhaarCard, MasterFarmerModel farmerModel) throws IOException {
        if (aadhaarCard == null || aadhaarCard.isEmpty()) {
            throw new FileException(StatusEnum.FAILED, "Aadhaar file is empty or null");
        }
        FileImageModel imageModel = new FileImageModel();
        imageModel.setName(aadhaarCard.getName());
        imageModel.setType(aadhaarCard.getContentType());
        imageModel.setImageData(aadhaarCard.getBytes());
        imageModel.setFarmerModel(farmerModel);
        try {
            fileImageRepository.save(imageModel);
        } catch (Exception e) {
            throw new FileException(StatusEnum.FAILED,
                    "Failed to save aadhaar file: " + e.getMessage());
        }    }
}
