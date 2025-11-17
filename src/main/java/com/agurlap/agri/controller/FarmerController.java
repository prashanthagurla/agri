package com.agurlap.agri.controller;

import com.agurlap.agri.dto.AddFarmerDTO;
import com.agurlap.agri.dto.ResponseDTO;
import com.agurlap.agri.enums.StatusEnum;
import com.agurlap.agri.exceptions.FileException;
import com.agurlap.agri.service.FarmerService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;

@RestController
@RequestMapping("/rest/api/v1")
public class FarmerController {
    private FarmerService farmerService;

    public FarmerController(FarmerService farmerService) {
        this.farmerService = farmerService;
    }

    @PostMapping("/farmer/add/farmer")
    public ResponseDTO addFarmer(@Valid @RequestPart("farmerDTO") AddFarmerDTO addFarmerDTO, @RequestPart("aadhaar") MultipartFile aadhaarCard){
        try{
            boolean farmerDataAdded = farmerService.addFarmer(addFarmerDTO,aadhaarCard);
            if (farmerDataAdded){
                return ResponseDTO.success(StatusEnum.SUCCESS,"Successfully added farmer data");
            }else {
                return ResponseDTO.error(StatusEnum.FAILED,"Failed to add farmer data",new AddFarmerDTO());
            }
       }catch (FileException e){
           return ResponseDTO.error(StatusEnum.FAILED,"Failed to process aadhaar file: " + e.getMessage() );
       }
        catch (Exception e){
            return  ResponseDTO.error(StatusEnum.FAILED,"An unexpected error occurred: " + e.getMessage());
        }

    }

}
