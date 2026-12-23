package com.concurrency.demo;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertFalse;

class VolatileFlagTest {

    @Test
    void testVisibility() throws InterruptedException {
        VolatileFlag flag = new VolatileFlag();
        Thread worker = new Thread(flag::run);

        worker.setDaemon(true);
        worker.start();

        System.out.println("Рабочий поток запущен");
        System.out.println("Начальное значение running = true");

        Thread.sleep(500);

        flag.stop();

        System.out.println("Значение running изменено на false");

        worker.join(2000);

        boolean alive = worker.isAlive();
        if (alive) {
            System.out.println("Таймаут: поток продолжает работать");
        } else {
            System.out.println("Поток успешно завершён");
        }

        assertFalse(alive, "Поток не завершился за отведённое время");
    }
}