package com.concurrency.demo;

public class VolatileFlag {

    private boolean running = true;

    public void run() {
        while (running) {
        }
    }

    public void stop() {
        running = false;
    }
}