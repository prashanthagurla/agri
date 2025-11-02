package com.agurlap.agri.dto;

import com.agurlap.agri.enums.StatusEnum;

public class ResponseDTO {
    private boolean success;
    private String status;
    private String message;
    private Object data;
    private StatusEnum statusEnum;

    public ResponseDTO() {
    }


    public ResponseDTO(boolean success, String status, String message, Object data, StatusEnum statusEnum) {
        this.success = success;
        this.status = status;
        this.message = message;
        this.data = data;
        this.statusEnum = statusEnum;
    }

    public ResponseDTO(boolean success, String code, String message, Object data) {
        this.success = success;
        this.status = code;
        this.message = message;
        this.data = data;
    }

    public ResponseDTO(boolean success, String code, String message) {
        this.success = success;
        this.status = code;
        this.message = message;
    }

    //Static helper methods for success and failure with data
    public static ResponseDTO success(StatusEnum statusEnum, String message, Object data){
        return new ResponseDTO(true,statusEnum.code(),message,data);
    }
    public static ResponseDTO error(StatusEnum statusEnum, String message, Object data){
        return new ResponseDTO(false,statusEnum.code(),message,data);
    }
    //Static helper methods for success and failure with data
    public static ResponseDTO success(StatusEnum statusEnum, String message){
        return new ResponseDTO(true,statusEnum.code(),message);
    }
    public static ResponseDTO error(StatusEnum statusEnum, String message){
        return new ResponseDTO(false,statusEnum.code(),message);
    }


    public boolean isSuccess() {
        return success;
    }

    public void setSuccess(boolean success) {
        this.success = success;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public Object getData() {
        return data;
    }

    public void setData(Object data) {
        this.data = data;
    }

    public StatusEnum getStatusEnum() {
        return statusEnum;
    }

    public void setStatusEnum(StatusEnum statusEnum) {
        this.statusEnum = statusEnum;
    }
}
