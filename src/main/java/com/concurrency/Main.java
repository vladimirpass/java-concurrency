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

        boolean sequentialResult = transferCheck.checkSequentially(clientId, balance, amount);
        long sequentialTime = (System.nanoTime() - start) / 1_000_000;

        System.out.println("Результат проверки: " + sequentialResult);
        System.out.println("Время выполнения: " + sequentialTime + " мс");

        System.out.println();
        System.out.println("Параллельное выполнение проверок");

        start = System.nanoTime();
        boolean parallelResult = transferCheck.checkInParallel(clientId, balance, amount);

        long parallelTime = (System.nanoTime() - start) / 1_000_000;

        System.out.println("Результат проверки: " + parallelResult);
        System.out.println("Время выполнения: " + parallelTime + " мс");

        System.out.println();
        System.out.println("Сравнение результатов");
        System.out.println("Последовательно: " + sequentialTime + " мс");
        System.out.println("Параллельно: " + parallelTime + " мс");
        System.out.println("Экономия времени: " + (sequentialTime - parallelTime) + " мс");

        System.out.printf("Ускорение: %.2f раза%n", (double) sequentialTime / parallelTime);
    }
}