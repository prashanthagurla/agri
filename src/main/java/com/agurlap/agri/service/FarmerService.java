package com.agurlap.agri.service;

import com.agurlap.agri.dto.AddFarmerDTO;
import com.agurlap.agri.model.MasterFarmerModel;
import com.agurlap.agri.repository.MasterFarmerRepository;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

@Service
public class FarmerService {
    private MasterFarmerRepository farmerRepository;

    public boolean addFarmer(AddFarmerDTO farmerDTO, MultipartFile aadhaarCard){
        MasterFarmerModel farmerModel = new MasterFarmerModel();
        farmerModel.setContactNumber(farmerDTO.getPhoneNumber());
        farmerModel.setFarmerName(farmerDTO.getFarmerName());
        farmerModel.setDateOfBirth(farmerDTO.getDateOfBirth());
        farmerModel.setAlternatePhoneNumber(farmerDTO.getAlternatePhoneNumber());
        farmerModel.setFarmerType(farmerDTO.getFarmerType());
        farmerModel.setGender(farmerDTO.getGender());
        farmerModel.setAadhaarNumber(farmerDTO.getAadhaarNumber());
        farmerModel.setPassword(farmerDTO.getPassword());
        farmerModel.setEmail(farmerDTO.getEmail());
        farmerModel.setAcresOfLand(farmerDTO.getAcresOfLand());

        farmerRepository.save(farmerModel);
        return true;

      }


}
