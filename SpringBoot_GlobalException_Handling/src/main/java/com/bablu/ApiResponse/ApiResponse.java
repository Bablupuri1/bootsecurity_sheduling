package com.bablu.ApiResponse;

public class ApiResponse<T> {
    private String message;
    private T data;
    private int statusCode;
    private boolean status;

    public ApiResponse(String message, T data, int statusCode, boolean status) {
        this.message = message;
        this.data = data;
        this.statusCode = statusCode;
        this.status = status;
    }

    // Getters & Setters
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

    public int getStatusCode() {
        return statusCode;
    }
    public void setStatusCode(int statusCode) {
        this.statusCode = statusCode;
    }

    public boolean isStatus() {
        return status;
    }
    public void setStatus(boolean status) {
        this.status = status;
    }
}
