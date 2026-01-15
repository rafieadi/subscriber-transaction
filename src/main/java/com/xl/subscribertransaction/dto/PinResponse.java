package com.xl.subscribertransaction.dto;

import lombok.Data;

@Data
public class PinResponse {
    private String status;
    private String code;
    private String message;
    private String data;
}