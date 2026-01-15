package com.xl.subscribertransaction.service;

import com.xl.subscribertransaction.dto.MonthlyTransactionResponse;
import com.xl.subscribertransaction.exception.UnauthorizedException;
import com.xl.subscribertransaction.repository.TransactionRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TransactionService {

    private final TransactionRepository repository;
    private final PinValidationService pinService;

    public TransactionService(TransactionRepository repository,
                              PinValidationService pinService) {
        this.repository = repository;
        this.pinService = pinService;
    }

    public List<MonthlyTransactionResponse> getMonthlySummary(
            String msisdn,
            String inputPin
    ) {
        String validPin = pinService.getValidPin(msisdn);

        if (!validPin.equals(inputPin)) {
            throw new UnauthorizedException("Invalid PIN");
        }

        return repository.findMonthlySummary(msisdn);
    }
}
