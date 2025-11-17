package com.agurlap.agri.exceptions;

import com.agurlap.agri.enums.StatusEnum;

public class FileException extends RuntimeException {
    private final StatusEnum statusEnum;
    public FileException(StatusEnum statusEnum,String message) {
        super(message);
        this.statusEnum = statusEnum;
    }
    public StatusEnum getStatus(){
        return statusEnum;
    }
}
