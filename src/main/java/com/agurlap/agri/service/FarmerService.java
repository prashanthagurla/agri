package com.agurlap.agri.service;

import com.agurlap.agri.dto.AddFarmerDTO;
import com.agurlap.agri.dto.AddressDTO;
import com.agurlap.agri.enums.StatusEnum;
import com.agurlap.agri.exceptions.FileException;
import com.agurlap.agri.model.AddressModel;
import com.agurlap.agri.model.MasterFarmerModel;
import com.agurlap.agri.repository.AddressRepository;
import com.agurlap.agri.repository.MasterFarmerRepository;
import org.apache.tomcat.util.http.fileupload.FileUploadException;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;

@Service
public class FarmerService {
    private MasterFarmerRepository farmerRepository;
    private ImageService imageService;
    private AddressRepository addressRepository;

    public FarmerService(MasterFarmerRepository farmerRepository, ImageService imageService, AddressRepository addressRepository) {
        this.farmerRepository = farmerRepository;
        this.imageService = imageService;
        this.addressRepository = addressRepository;
    }

    public boolean addFarmer(AddFarmerDTO farmerDTO, MultipartFile aadhaarCard) throws FileException, IOException {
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
        farmerModel.setEducationLevel(farmerDTO.getEducationLevel());
        farmerModel.setMaritalStatus(farmerDTO.getMaritalStatus());

        farmerRepository.save(farmerModel);
        if (farmerDTO.getAddressDTO() != null){
           AddressModel address = buildFarmerAddress(farmerDTO.getAddressDTO(),farmerModel);
           farmerModel.setFarmerAddress(address);
        }
        if(aadhaarCard != null && !aadhaarCard.isEmpty()){
            imageService.saveFarmerFiles(aadhaarCard,farmerModel);
        }
        return true;
      }

    private AddressModel buildFarmerAddress(AddressDTO addressDTO, MasterFarmerModel farmerModel) {
        AddressModel  farmerAddress = new AddressModel();
        farmerAddress.setVillage(addressDTO.getVillage());
        farmerAddress.setMandal(addressDTO.getMandal());
        farmerAddress.setDistrict(addressDTO.getDistrict());
        farmerAddress.setAddressType(addressDTO.getAddressType());
        farmerAddress.setFarmer(farmerModel);
        addressRepository.save(farmerAddress);
        return farmerAddress;
    }


}
