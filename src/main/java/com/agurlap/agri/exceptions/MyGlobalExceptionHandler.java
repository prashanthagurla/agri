package com.agurlap.agri.exceptions;

import com.agurlap.agri.dto.ResponseDTO;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.io.IOException;

@RestControllerAdvice
public class MyGlobalExceptionHandler {

    @ExceptionHandler(APIException.class)
    public ResponseDTO handleAPIException(APIException ex){
        return ResponseDTO.error(ex.getStatus(),ex.getMessage());
    }
//    @ExceptionHandler(IOException.class)
//    public ResponseDTO handleIOException(IOException ex){
//        return ResponseDTO.error(ex.getS)
//    }
    @ExceptionHandler(FileException.class)
    public ResponseDTO handleFileException(FileException ex){
        return ResponseDTO.error(ex.getStatus(),ex.getMessage());
    }


}
