package com.concurrency.demo;

import com.concurrency.model.Account;
import org.junit.jupiter.api.Test;

import java.lang.management.ManagementFactory;
import java.lang.management.ThreadMXBean;
import java.math.BigDecimal;
import java.util.Arrays;

import static org.junit.jupiter.api.Assertions.*;

class DeadlockTest {

    @Test
    void testDeadlock() throws InterruptedException {
        Account account1 = new Account(1L, 1L, "ACC-001", new BigDecimal("1000.00"));
        Account account2 = new Account(2L, 2L, "ACC-002", new BigDecimal("1000.00"));

        Deadlock deadlock = new Deadlock();
        BigDecimal amount = new BigDecimal("100.00");

        Thread thread1 = new Thread(() -> {
            try {
                deadlock.transfer(account1, account2, amount);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }, "Поток-1");

        Thread thread2 = new Thread(() -> {
            try {
                deadlock.transfer(account2, account1, amount);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }, "Поток-2");

        thread1.start();
        thread2.start();

        ThreadMXBean threadMXBean = ManagementFactory.getThreadMXBean();
        boolean deadlockDetected = false;

        try {
            long deadline = System.nanoTime() + 3_000_000_000L;

            while (System.nanoTime() < deadline) {
                long[] ids = threadMXBean.findDeadlockedThreads();

                if (ids != null && Arrays.stream(ids).anyMatch(id -> id == thread1.threadId())
                        && Arrays.stream(ids).anyMatch(id -> id == thread2.threadId())) {

                    deadlockDetected = true;

                    System.out.println("Обнаружен Deadlock!");
                    System.out.println("Поток-1 ожидает освобождения счёта 2");
                    System.out.println("Поток-2 ожидает освобождения счёта 1");
                    System.out.println("Встречные переводы заблокированы");

                    break;
                }
                Thread.sleep(100);
            }
        } finally {
            thread1.interrupt();
            thread2.interrupt();

            thread1.join(1000);
            thread2.join(1000);
        }

        assertTrue(deadlockDetected, "Deadlock не обнаружен");
        assertFalse(thread1.isAlive());
        assertFalse(thread2.isAlive());

        System.out.println("Потоки завершены");
    }
}