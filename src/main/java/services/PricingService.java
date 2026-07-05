package services;

import java.util.Random;

public class PricingService implements Runnable {
    private volatile boolean running = true;
    private volatile int lastFluctuation = 0;
    private final Random random = new Random();

    public void startDynamicPricing() {
        Thread pricingThread = new Thread(this);
        pricingThread.setDaemon(true); // runs in background
        pricingThread.start();
    }

    public int getPriceFluctuation() {
        return lastFluctuation;
    }

    @Override
    public void run() {
        while (running) {
            try {
                Thread.sleep(5000); // update every 5 seconds
                lastFluctuation = random.nextInt(201) - 100; // range: -100 to +100
            } catch (InterruptedException e) {
                running = false;
                Thread.currentThread().interrupt();
            }
        }
    }

    public void stopDynamicPricing() {
        running = false;
    }
}