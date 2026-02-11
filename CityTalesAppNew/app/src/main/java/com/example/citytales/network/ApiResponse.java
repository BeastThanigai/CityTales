package com.example.citytales.network;

public class ApiResponse<T> {
    private String message;
    private T data;

    public String getMessage() { return message; }
    public T getData() { return data; }

    public void setMessage(String message) { this.message = message; }
    public void setData(T data) { this.data = data; }
}
