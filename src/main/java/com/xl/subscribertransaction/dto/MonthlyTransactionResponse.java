package com.xl.subscribertransaction.dto;

public interface MonthlyTransactionResponse {

    String getMonth();

    Long getTotalAmount();

    Long getTotalTransaction();
}
