package com.agurlap.agri.controller;

import com.agurlap.agri.dto.EmailRequestDTO;
import com.agurlap.agri.dto.ResponseDTO;
import com.agurlap.agri.enums.StatusEnum;
import com.agurlap.agri.service.BulkEmailService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.awt.*;
import java.util.Arrays;
import java.util.List;

@RestController
@RequestMapping("/rest/api")
public class EmailController {
    @Autowired
    private BulkEmailService bulkEmailService;

    @PostMapping(value = "/send-bulkEmails",consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseDTO sendBulkEmails(@RequestPart("recipientsEmails") String recipientsEmails,
                                      @RequestPart("subject")String subject,
                                      @RequestPart("body")String body,
                                      @RequestPart(value = "file",required = false)MultipartFile file){

        // Remove brackets and quotes if present
        recipientsEmails = recipientsEmails.replace("[", "")
                .replace("]", "")
                .replace("\"", "")
                .trim();
        List<String> emailList = Arrays.asList(recipientsEmails.split(","));

        boolean isSent =  bulkEmailService.sendBulkEmails(emailList,subject,body,file);
      if (isSent){
          return ResponseDTO.success(StatusEnum.EMSS,"Emails sent successfully");
      }else {
          return ResponseDTO.error(StatusEnum.EMSU,"Emails sent Unsuccessful");
      }

    }
}
