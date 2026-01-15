package com.xl.subscribertransaction.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class ApiResponse<T> {

    private String status;
    private String code;
    private String message;
    private T data;

    public static <T> ApiResponse<T> success(T data) {
        return new ApiResponse<>("ok", "00", "success", data);
    }

    public static <T> ApiResponse<T> failed(String code, String message) {
        return new ApiResponse<>("failed", code, message, null);
    }
}

