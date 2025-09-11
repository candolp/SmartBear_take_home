package com.andela.smartbear.candolp.spoken_time.models;

import java.time.LocalDateTime;
import java.util.List;


public class SpokenTimeResponse<T> {
    private boolean success;
    private String message;
    public T data;
    private LocalDateTime responseTime;
    private List<String> errors;



    public SpokenTimeResponse(boolean success, String message, T data) {
        this(success, message, data, LocalDateTime.now(), null);
    }
    public SpokenTimeResponse() {
        this(true, "Success", null);
    }
    public SpokenTimeResponse(boolean success, String message) {
        this(success, message, null);
    }


    public SpokenTimeResponse(T data) {
        this(true, "Success", data);
    }

    public SpokenTimeResponse(List<String> errors) {
        this(false, "Errors", null, LocalDateTime.now(), errors);
    }

    public SpokenTimeResponse(boolean success, String message, T data, LocalDateTime responseTime, List<String> errors) {
        this.success = success;
        this.message = message;
        this.data = data;
        this.responseTime = responseTime;
        this.errors = errors;
    }

    public boolean isSuccess() {
        return success;
    }

    public void setSuccess(boolean success) {
        this.success = success;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public T getData() {
        return data;
    }

    public void setData(T data) {
        this.data = data;
    }

    public LocalDateTime getResponseTime() {
        return responseTime;
    }

    public void setResponseTime(LocalDateTime responseTime) {
        this.responseTime = responseTime;
    }

    public List<String> getErrors() {
        return errors;
    }

    public void setErrors(List<String> errors) {
        this.errors = errors;
    }
}
