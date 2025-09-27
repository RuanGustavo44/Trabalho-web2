package com.demo.demo.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ApiError {

    private String status;
    private String errorMessage;

    public ApiError(String status, String errorMessage) {
        this.status = status;
        this.errorMessage = errorMessage;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getErrorMessage() {
        return errorMessage;
    }

    public void setErrorMessage(String errorMessage) {
        this.errorMessage = errorMessage;
    }
}