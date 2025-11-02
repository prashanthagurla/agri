package com.agurlap.agri.service;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.HashMap;
import java.util.Map;


@Service
public class SMSService {

    @Value("${fast2sms.key}")
    private String apiKey;

    @Value("${fast2sms.url}")
    private String apiUrl;

    // RestTemplate for making HTTP requests
    private final RestTemplate restTemplate;

    private static final Logger log = LoggerFactory.getLogger(SMSService.class);


    @Autowired
    public SMSService(RestTemplate restTemplate){
        super();
        this.restTemplate = restTemplate;
    }

    public boolean sendSMS(String phoneNumber, String message) {
        try{
            //Set up HTTP headers for the API request
            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.APPLICATION_JSON);
            headers.set("authorization",apiKey);

            //Construct the request body with SMS details
            Map<String,Object> requestBody = new HashMap<>();
            requestBody.put("message",getOptMessageWithOtp(message));
            requestBody.put("route","q");
            requestBody.put("numbers",phoneNumber);

            HttpEntity<Map<String , Object>> request = new HttpEntity<>(requestBody,headers);
            String response = restTemplate.postForObject(apiUrl,request,String.class);

            log.info("SMS sent successfully to {}. Response: {}", phoneNumber, response);

            return true;
        }catch (Exception e){
            log.error("Error sending SMS to {}: {}", phoneNumber, e.getMessage());

            return false;
        }


    }

    private Object getOptMessageWithOtp(String message) {
        return "Your OTP for Reset Password is " + message +
                ". Please do not share this OTP with anyone. It is valid for 5 minutes.";
    }
}
