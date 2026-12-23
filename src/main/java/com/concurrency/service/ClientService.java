package com.concurrency.service;

public class ClientService {

    public boolean checkClient(Long clientId) {
        try {
            System.out.println("Начата проверка клиента");
            Thread.sleep(1000);
            System.out.println("Проверка клиента завершена");

            return clientId != null && clientId > 0;
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            throw new IllegalStateException("Проверка клиента прервана", e);
        }
    }
}