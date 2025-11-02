package com.agurlap.agri.controller;

import com.agurlap.agri.dto.ResponseDTO;
import com.agurlap.agri.enums.StatusEnum;
import com.agurlap.agri.service.UserService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/rest/api/v1/public")
public class AuthController {

    private UserService userService;

    public AuthController(UserService userService) {
        this.userService = userService;
    }
    @GetMapping("/createAccount")
    public ResponseDTO createAccount(@RequestParam("contact") String contact){
        if (contact == null || contact.isBlank()){
            return ResponseDTO.error(StatusEnum.CNCBN,"Please enter your contact or email");

        }
        Boolean check = userService.generateOtp(contact);
        if (check){
            return  ResponseDTO.success(StatusEnum.OTPGS,"OTP Generated Successfully");
        }
        return ResponseDTO.error(StatusEnum.OTPGF,"Failed to generate OTP");
    }
    @PostMapping("/verifyOtp")
    public ResponseDTO verifyEmail(@RequestParam("contact") String contact, @RequestParam("otp") String otp){
        if(contact == null || contact.isBlank()){
            return ResponseDTO.error(StatusEnum.CNCBN,"Please enter your contact or email");

        }
        if (otp == null || otp.isBlank()){
            return ResponseDTO.error(StatusEnum.OTPCBN,"Please enter your otp");
        }
         return userService.verifyOtp(contact,  otp);

    }




}
