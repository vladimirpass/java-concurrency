package com.concurrency.demo;

import com.concurrency.model.Account;

import java.math.BigDecimal;

public class RaceCondition {

    private final Account account;

    public RaceCondition(Account account) {
        this.account = account;
    }

    public void deposit(BigDecimal amount) {
        account.changeBalance(account.getBalance().add(amount));
    }

    public void withdraw(BigDecimal amount) {
        account.changeBalance(account.getBalance().subtract(amount));
    }
}