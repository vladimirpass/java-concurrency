package com.concurrency;

import com.concurrency.demo.TransferCheck;
import com.concurrency.service.AntiFraudService;
import com.concurrency.service.BalanceService;
import com.concurrency.service.ClientService;

import java.math.BigDecimal;

public class Main {

    public static void main(String[] args) {
        TransferCheck transferCheck = new TransferCheck(
                new ClientService(),
                new BalanceService(),
                new AntiFraudService()
        );

        Long clientId = 1L;
        BigDecimal balance = new BigDecimal("50000.00");
        BigDecimal amount = new BigDecimal("10000.00");
        System.out.println("Последовательное выполнение проверок");

        long start = System.nanoTime();

        boolean result = transferCheck.checkSequentially(clientId, balance, amount);
        long duration = (System.nanoTime() - start) / 1_000_000;

        System.out.println("Результат проверки: " + result);
        System.out.println("Время выполнения: " + duration + " мс");
    }
}