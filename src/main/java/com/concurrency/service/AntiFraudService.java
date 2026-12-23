package com.concurrency.service;

import java.math.BigDecimal;

public class AntiFraudService {

    private static final BigDecimal LIMIT = new BigDecimal("100000.00");

    public boolean checkTransaction(BigDecimal amount) {
        try {
            System.out.println("Начата проверка антифрода");
            Thread.sleep(3000);
            System.out.println("Проверка антифрода завершена");

            return amount.compareTo(LIMIT) <= 0;
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            throw new IllegalStateException("Проверка антифрода прервана", e);
        }
    }
}