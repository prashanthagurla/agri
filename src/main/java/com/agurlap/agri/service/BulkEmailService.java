package com.agurlap.agri.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

@Service
public class BulkEmailService {
    @Autowired
    private EmailService emailService;

    public boolean sendBulkEmails(List<String> recipientEmails, String subject, String body, MultipartFile file){
        boolean allSent = true;
        for (String email : recipientEmails){
            boolean status = emailService.sendEmail(email,subject,body,file);
            if (status){
                System.out.println("Email sent successfully to: "+ email);

            }else {
                System.err.println("Failed to send email to: "+ email);
                return false;
            }

        }
        return allSent;
    }
}
