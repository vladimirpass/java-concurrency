package com.concurrency.demo;

import com.concurrency.service.AntiFraudService;
import com.concurrency.service.BalanceService;
import com.concurrency.service.ClientService;

import java.math.BigDecimal;

public class TransferCheck {

    private final ClientService clientService;
    private final BalanceService balanceService;
    private final AntiFraudService antiFraudService;

    public TransferCheck(ClientService clientService, BalanceService balanceService, AntiFraudService antiFraudService) {
        this.clientService = clientService;
        this.balanceService = balanceService;
        this.antiFraudService = antiFraudService;
    }

    public boolean checkSequentially(Long clientId, BigDecimal balance, BigDecimal amount) {
        boolean clientValid = clientService.checkClient(clientId);
        boolean balanceValid = balanceService.checkBalance(balance, amount);
        boolean transactionValid = antiFraudService.checkTransaction(amount);

        return clientValid && balanceValid && transactionValid;
    }
}