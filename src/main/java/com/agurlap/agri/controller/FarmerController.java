package com.agurlap.agri.controller;

import com.agurlap.agri.dto.AddFarmerDTO;
import com.agurlap.agri.dto.ResponseDTO;
import com.agurlap.agri.enums.StatusEnum;
import com.agurlap.agri.service.FarmerService;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

@RestController
@RequestMapping("/rest/api")
public class FarmerController {
    private FarmerService farmerService;

    public FarmerController(FarmerService farmerService) {
        this.farmerService = farmerService;
    }

    @PostMapping("/farmer/add/name-password")
    public ResponseDTO addFarmer(@RequestPart AddFarmerDTO addFarmerDTO, @RequestPart MultipartFile aadhaarCard){
        try{
            boolean farmerDataAdded = farmerService.addFarmer(addFarmerDTO,aadhaarCard);
            if (farmerDataAdded){
                return ResponseDTO.success(StatusEnum.SUCCESS,"Successfully added farmer data");
            }else {
                return ResponseDTO.error(StatusEnum.FAILED,"Failed to add farmer data",new AddFarmerDTO());
            }
        }catch (Exception e){
            return  ResponseDTO.error(StatusEnum.FAILED,"An unexpected error occurred: " + e.getMessage());
        }

    }

}
