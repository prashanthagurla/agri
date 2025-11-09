package com.agurlap.agri.service;

import com.agurlap.agri.dto.ResponseDTO;
import com.agurlap.agri.enums.RoleEnum;
import com.agurlap.agri.enums.StatusEnum;
import com.agurlap.agri.exceptions.APIException;
import com.agurlap.agri.model.UserMasterModel;
import com.agurlap.agri.repository.UserMasterRepository;
import org.apache.catalina.User;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.Optional;
import java.util.regex.Pattern;

@Service
public class UserService {
    private OtpService otpService;
    private EmailService emailService;
    private SMSService smsService;
    private UserMasterRepository userMasterRepository;

    public UserService(OtpService otpService, EmailService emailService, SMSService smsService, UserMasterRepository userMasterRepository) {
        this.otpService = otpService;
        this.emailService = emailService;
        this.smsService = smsService;
        this.userMasterRepository = userMasterRepository;
    }

    private static final Logger log = LoggerFactory.getLogger(UserService.class);


    public Boolean generateOtp(String contact) {
        String otp = otpService.generateOtp(contact);
        Boolean isOtpSent = false;
        if (Pattern.matches("^[A-Za-z0-9._%+-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$",contact)){
            Optional<UserMasterModel> user = userMasterRepository.findByContact(contact);
            if (user.isPresent()){
                log.info("OTP generated for Reset Password");
                isOtpSent = emailService.sendEmail(contact,"Otp for Reset Password",otp,null);
            }else {
                log.info("OTP for email verification");
                isOtpSent = emailService.sendEmail(contact,"OTP for email verification",otp,null);
            }

        }else if (Pattern.matches("^(\\\\+91[-\\\\s]?)?[0]?(91)?[6-9]\\\\d{9}$",contact)){

        }
        else {
            log.info("Please enter valid formate for the contact");
            throw  new APIException(StatusEnum.IF,"Invalid Format of the contact! Please enter a valid Format");

        }
        if (isOtpSent){
            log.info("OTP sent successfully");
            return true;
        }else {
            log.info("Failed to send OTP");
            return false;
        }

    }

    public ResponseDTO verifyOtp(String contact, String otp) {
        boolean isValidOtp;
        try{
             isValidOtp = otpService.validateOtp(contact,otp);

        }catch (APIException ex){
            log.error("OTP Validation Exception: {}",contact);
            throw ex;
        }
        Optional<UserMasterModel> user = userMasterRepository.findByContact(contact);

        if (isValidOtp){
            log.info("Otp Verified: {}",contact);
            otpService.markContactVerified(contact);
            log.info("marked contact as verified: {}",contact);
            String msg;
            if (user.isPresent()){
                msg = "OTP verified successfully. You can now reset you password.";
            }else {
                // add new user to db
                UserMasterModel newUser = new UserMasterModel();
                newUser.setContact(contact);
                newUser.setCreatedAt(LocalDateTime.now());
                newUser.setRole(RoleEnum.FARMER);
                userMasterRepository.save(newUser);
                msg = "OTP verified successfully. You can now set your password.";
                log.info("New user saved: {}",newUser.getContact());
            }

            return ResponseDTO.success(StatusEnum.OTPVS,msg);

        }
        int attempts = otpService.getWrongAttempts(contact);
        if (attempts >= 3){
            log.error("Too many wrong attempts. Please try again later: {}",contact);
            throw new APIException(StatusEnum.OAE,"Too many wrong attempts. Please try again later.");

        }
        return ResponseDTO.error(StatusEnum.NVOTP,"Invalid OTP. You have " + (3 - attempts)+ " attempts left.");

    }
}
