package com.xl.subscribertransaction.controller;

import com.xl.subscribertransaction.dto.ApiResponse;
import com.xl.subscribertransaction.dto.MonthlyTransactionResponse;
import com.xl.subscribertransaction.service.TransactionService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/subscriber")
public class TransactionController {

    private final TransactionService service;

    public TransactionController(TransactionService service) {
        this.service = service;
    }

    @GetMapping("/{msisdn}/transactions/monthly")
    public ApiResponse<List<MonthlyTransactionResponse>> getMonthlyTransaction(
            @PathVariable String msisdn,
            @RequestHeader("X-PIN") String pin
    ) {
        return ApiResponse.success(
                service.getMonthlySummary(msisdn, pin)
        );
    }
}

