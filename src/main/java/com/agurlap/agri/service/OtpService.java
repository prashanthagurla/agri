package com.agurlap.agri.service;

import com.agurlap.agri.enums.StatusEnum;
import com.agurlap.agri.exceptions.APIException;
import com.agurlap.agri.util.AppConstants;
import com.agurlap.agri.util.OtpDetails;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@Service
public class OtpService {
    private static final Logger log = LoggerFactory.getLogger(OtpService.class);
    Map<String ,OtpDetails> otpStorage = new ConcurrentHashMap<>();
    Map<String,Integer> attemptStorage = new ConcurrentHashMap<>();
    Map<String,LocalDateTime> verifiedEamils = new ConcurrentHashMap<>();



    public String generateOtp(String contact) {
        int otpLength = 4;
        StringBuilder otp = new StringBuilder();
        for (int i = 0; i<otpLength; i++){
            otp.append((int) (Math.random()*10));
        }
        LocalDateTime expirationTime = LocalDateTime.now().plusMinutes(AppConstants.OTP_EXPIRATION_MINUTES);
        otpStorage.put(contact,new OtpDetails(otp.toString(),expirationTime));
        attemptStorage.put(contact,1);

        return getOtpMessageWithOtp(otp.toString());


    }

    private String getOtpMessageWithOtp(String otp) {
        return "Your OTP is " + otp + ". Please do not share this OTP with anyone. It is valid for 5 minutes. ";
    }

    public Boolean validateOtp(String contact, String otp) {
        if(otpStorage.containsKey(contact)){
            OtpDetails otpDetails = otpStorage.get(contact);

            if (LocalDateTime.now().isAfter(otpDetails.expirationTime())){
                log.info("OTP is expired");
                otpStorage.remove(contact);
                throw new APIException(StatusEnum.OTPEXP,"OTP Expired! Request for new otp");

            }
            // Check it the OTP matches
            if (otp.equals(otpDetails.otp())){
                otpStorage.remove(contact);
                verifiedEamils.put(contact,LocalDateTime.now());
                return true;
            }

        }
        attemptStorage.put(contact,attemptStorage.getOrDefault(contact,0) +1);
            return false;



    }

    public int getWrongAttempts(String contact) {
        return attemptStorage.getOrDefault(contact,0);
    }

    public void markContactVerified(String contact) {
        verifiedEamils.put(contact,LocalDateTime.now());
    }
}
