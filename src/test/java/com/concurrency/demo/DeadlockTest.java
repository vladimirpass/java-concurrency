package com.concurrency.demo;

import com.concurrency.model.Account;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.FutureTask;
import java.util.concurrent.TimeUnit;

import static org.junit.jupiter.api.Assertions.*;

class DeadlockTest {

    @Test
    void testDeadlock() throws Exception {
        Account account1 = new Account(1L, 1L, "ACC-001", new BigDecimal("1000.00"));
        Account account2 = new Account(2L, 2L, "ACC-002", new BigDecimal("1000.00"));

        Deadlock deadlock = new Deadlock();
        BigDecimal amount = new BigDecimal("100.00");

        CountDownLatch startLatch = new CountDownLatch(1);

        FutureTask<Void> task1 = new FutureTask<>(() -> {
            startLatch.await();
            deadlock.transfer(account1, account2, amount);
            return null;
        });

        FutureTask<Void> task2 = new FutureTask<>(() -> {
            startLatch.await();
            deadlock.transfer(account2, account1, amount);
            return null;
        });

        Thread thread1 = new Thread(task1, "Поток-1");
        Thread thread2 = new Thread(task2, "Поток-2");

        thread1.start();
        thread2.start();

        startLatch.countDown();

        try {
            task1.get(3, TimeUnit.SECONDS);
            task2.get(3, TimeUnit.SECONDS);
        } finally {
            task1.cancel(true);
            task2.cancel(true);
        }

        System.out.println("Оба перевода успешно завершены");
        System.out.println("Deadlock не обнаружен");
        System.out.println("Баланс счёта 1: " + account1.getBalance());
        System.out.println("Баланс счёта 2: " + account2.getBalance());

        assertEquals(new BigDecimal("1000.00"), account1.getBalance());
        assertEquals(new BigDecimal("1000.00"), account2.getBalance());
    }
}