package com.concurrency.demo;

import com.concurrency.model.Account;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CountDownLatch;

import static org.junit.jupiter.api.Assertions.assertEquals;

class RaceConditionTest {

    @Test
    void testRaceCondition() throws InterruptedException {
        int threadCount = 50;
        int operationsPerThread = 10_000;

        BigDecimal initialBalance = new BigDecimal("1000000.00");
        BigDecimal amount = new BigDecimal("1.00");

        Account account = new Account(1L, 1L, "ACC-001", initialBalance);
        RaceCondition raceCondition = new RaceCondition(account);

        CountDownLatch startLatch = new CountDownLatch(1);
        List<Thread> threads = new ArrayList<>();

        for (int i = 0; i < threadCount; i++) {
            boolean deposit = i % 2 == 0;

            Thread thread = new Thread(() -> {
                try {
                    startLatch.await();
                    for (int j = 0; j < operationsPerThread; j++) {
                        if (deposit) {
                            raceCondition.deposit(amount);
                        } else {
                            raceCondition.withdraw(amount);
                        }
                    }
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
            });
            threads.add(thread);
            thread.start();
        }
        startLatch.countDown();

        for (Thread thread : threads) {
            thread.join();
        }

        BigDecimal actualBalance = account.getBalance();

        System.out.println("Количество потоков: " + threadCount);
        System.out.println("Операций на поток: " + operationsPerThread);
        System.out.println("Всего операций: " + threadCount * operationsPerThread);
        System.out.println("Начальный баланс: " + initialBalance);
        System.out.println("Ожидаемый баланс: " + initialBalance);
        System.out.println("Фактический баланс: " + actualBalance);
        System.out.println("Расхождение: " + initialBalance.subtract(actualBalance).abs());

        assertEquals(initialBalance, actualBalance);
    }
}