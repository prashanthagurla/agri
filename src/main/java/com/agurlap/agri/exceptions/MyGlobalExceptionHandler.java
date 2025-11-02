package com.agurlap.agri.exceptions;

import com.agurlap.agri.dto.ResponseDTO;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class MyGlobalExceptionHandler {

    @ExceptionHandler(APIException.class)
    public ResponseDTO handleAPIException(APIException ex){
        return ResponseDTO.error(ex.getStatus(),ex.getMessage());
    }

}
