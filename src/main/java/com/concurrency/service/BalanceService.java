package com.concurrency.service;

import java.math.BigDecimal;

public class BalanceService {

    public boolean checkBalance(BigDecimal balance, BigDecimal amount) {
        try {
            System.out.println("Начата проверка баланса");
            Thread.sleep(2000);
            System.out.println("Проверка баланса завершена");

            return balance.compareTo(amount) >= 0;
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            throw new IllegalStateException("Проверка баланса прервана", e);
        }
    }
}