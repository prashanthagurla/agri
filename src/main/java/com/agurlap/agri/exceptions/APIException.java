package com.agurlap.agri.exceptions;

import com.agurlap.agri.enums.StatusEnum;
import org.springframework.web.bind.annotation.ExceptionHandler;

public class APIException extends RuntimeException {

    private final StatusEnum statusEnum;
    public APIException(StatusEnum statusEnum, String message) {
        super(message);
        this.statusEnum = statusEnum;
    }
    public StatusEnum getStatus(){return statusEnum;}
}
