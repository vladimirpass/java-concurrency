package com.concurrency.demo;

import com.concurrency.model.Account;

import java.math.BigDecimal;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.locks.ReentrantLock;

public class Deadlock {

    private final Map<Long, ReentrantLock> locks = new ConcurrentHashMap<>();
    private final CountDownLatch latch = new CountDownLatch(2);

    public void transfer(Account from, Account to, BigDecimal amount) throws InterruptedException {

        ReentrantLock fromLock = locks.computeIfAbsent(from.getId(), id -> new ReentrantLock());
        ReentrantLock toLock = locks.computeIfAbsent(to.getId(), id -> new ReentrantLock());

        String threadName = Thread.currentThread().getName();

        fromLock.lockInterruptibly();
        try {
            System.out.println(threadName + " захватил блокировку счёта " + from.getId());

            latch.countDown();
            latch.await();

            System.out.println(threadName + " ожидает блокировку счёта " + to.getId());

            toLock.lockInterruptibly();
            try {
                from.changeBalance(from.getBalance().subtract(amount));
                to.changeBalance(to.getBalance().add(amount));

                System.out.println("Перевод успешно выполнен");
            } finally {
                toLock.unlock();
            }
        } finally {
            fromLock.unlock();
        }
    }
}