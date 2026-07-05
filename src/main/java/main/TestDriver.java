package main;

import models.*;
import services.*;
import java.time.LocalDate;
import java.util.*;

public class TestDriver {
    public static void main(String[] args) throws InterruptedException {
        // Create events
        ConcertEvent concert = new ConcertEvent("E1", "Rock Concert", 50,300.0, 500.0, 800.0,
                LocalDate.of(2025, 10, 29),
                10, 0.1, "Imagine Dragons");

        MovieEvent movie = new MovieEvent("E2", "Avengers", 100,
                200.0, 350.0, 600.0,
                LocalDate.of(2025, 10, 26),
                7, 0.15, "Russo Brothers");

        List<Event> events = new ArrayList<>();
        events.add(concert);
        events.add(movie);

        // Create PricingService and start its thread (for demonstration)
        PricingService pricingService = new PricingService();
        pricingService.startDynamicPricing();

        // Display initial events
        System.out.println("=== Events Info ===");
        for (Event e : events) {
            System.out.println(e);
        }

        // Dynamic pricing demo
        System.out.println("\n=== Dynamic Pricing Demo ===");
        Random rand = new Random();
        for (int i = 1; i <= 10; i++) {
            System.out.println("Iteration " + i);
            for (Event e : events) {
                // Random fluctuation per event (-50 to +50)
                double fluctuation = rand.nextInt(101) - 50; 

                // Show all seat types
                double regularPrice = e.calculatePrice("Regular") + fluctuation;
                double premiumPrice = e.calculatePrice("Premium") + fluctuation;
                double vipPrice = e.calculatePrice("VIP") + fluctuation;

                System.out.println(e.getName() + " | Regular: " + regularPrice
                        + " | Premium: " + premiumPrice
                        + " | VIP: " + vipPrice);
            }
            System.out.println("----------------------------");
            Thread.sleep(2000); // wait 2 seconds before next iteration
        }

        // Stop pricing thread
        pricingService.stopDynamicPricing();
    }
}