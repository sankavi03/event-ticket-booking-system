package services;

import models.*;
import java.time.LocalDate;
import java.util.*;

public class AdminService {
    private final EventService eventService;

    public AdminService(EventService eventService) {
        this.eventService = eventService;
    }

 
    public void addSampleEvents() {
        eventService.addEvent(
                "Rock Concert", "Concert", 50,
                300.0, 500.0, 800.0,
                LocalDate.now().plusDays(30),
                10, 0.1,
                "Imagine Dragons"
        );

        eventService.addEvent(
                "Avengers Movie", "Movie", 100,
                200.0, 350.0, 600.0,
                LocalDate.now().plusDays(20),
                7, 0.15,
                "Russo Brothers"
        );

        eventService.addEvent(
                "Classical Night", "Concert", 30,
                400.0, 600.0, 1000.0,
                LocalDate.now().plusDays(40),
                5, 0.1,
                "A. R. Rahman"
        );
    }

    // Add new event manually with full details
    public void addEventManually(Scanner sc) {
        System.out.print("Enter event name: ");
        String name = sc.nextLine();

        System.out.print("Enter category (Concert/Movie/Other): ");
        String category = sc.nextLine();

        System.out.print("Enter total seats: ");
        int seats = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Regular price: ");
        double regularPrice = sc.nextDouble();
        System.out.print("Enter Premium price: ");
        double premiumPrice = sc.nextDouble();
        System.out.print("Enter VIP price: ");
        double vipPrice = sc.nextDouble();
        sc.nextLine();

        System.out.print("Enter event date (YYYY-MM-DD): ");
        LocalDate eventDate = LocalDate.parse(sc.nextLine());

        System.out.print("Enter early bird days: ");
        int earlyBirdDays = sc.nextInt();
        System.out.print("Enter early bird discount (e.g., 0.1 for 10%): ");
        double earlyBirdDiscount = sc.nextDouble();
        sc.nextLine();

        String extraInfo = "";
        if (category.equalsIgnoreCase("Concert")) {
            System.out.print("Enter artist name: ");
            extraInfo = sc.nextLine();
        } else if (category.equalsIgnoreCase("Movie")) {
            System.out.print("Enter director name: ");
            extraInfo = sc.nextLine();
        }

        eventService.addEvent(
                name, category, seats,
                regularPrice, premiumPrice, vipPrice,
                eventDate, earlyBirdDays, earlyBirdDiscount,
                extraInfo
        );

        System.out.println("Event added successfully!");
    }

    //  Remove event
    public void removeEvent(Scanner sc) {
        System.out.print("Enter event ID to remove: ");
        String id = sc.nextLine();
        if (eventService.removeEvent(id)) {
            System.out.println("Event removed successfully!");
        } else {
            System.out.println(" Event not found!");
        }
    }
}
