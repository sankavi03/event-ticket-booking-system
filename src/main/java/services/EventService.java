package services;

import models.*;
import java.time.LocalDate;
import utils.Persistence;
import java.util.*;
import java.util.stream.Collectors;

public class EventService {
    private final List<Event> events = new ArrayList<>();

    public EventService() {
        // load persisted events if present
        List<Event> loaded = Persistence.loadEvents();
        if (!loaded.isEmpty()) {
            events.addAll(loaded);
        } else {
            // keep defaults (if any are added elsewhere)
        }
    }

    // Add an existing Event object
    public void addEvent(Event e) {
        events.add(e);
        Persistence.saveEvents(events);
    }

    // Add event dynamically (used by AdminService)
    public void addEvent(String name, String category, int seats,
                         double regularPrice, double premiumPrice, double vipPrice,
                         LocalDate eventDate, int earlyBirdDays, double earlyBirdDiscount,
                         String extraInfo) {
        String id = "E" + (events.size() + 1); // auto-generate ID like E1, E2, ...
        if ("Concert".equalsIgnoreCase(category)) {
            events.add(new ConcertEvent(id, name, seats,
                    regularPrice, premiumPrice, vipPrice,
                    eventDate, earlyBirdDays, earlyBirdDiscount,
                    extraInfo)); // extraInfo = artist
        } else if ("Movie".equalsIgnoreCase(category)) {
            events.add(new MovieEvent(id, name, seats,
                    regularPrice, premiumPrice, vipPrice,
                    eventDate, earlyBirdDays, earlyBirdDiscount,
                    extraInfo)); // extraInfo = director
        } else {
            events.add(new Event(id, name, category, seats,
                    regularPrice, premiumPrice, vipPrice,
                    eventDate, earlyBirdDays, earlyBirdDiscount));
        }
    }

    // List all events
    public List<Event> listEvents() {
        return new ArrayList<>(events);
    }

    // Find by ID
    public Optional<Event> findById(String id) {
        return events.stream().filter(e -> e.getId().equals(id)).findFirst();
    }

    // Remove by ID (used by Admin)
    public boolean removeEvent(String id) {
        boolean removed = events.removeIf(e -> e.getId().equals(id));
        if (removed) Persistence.saveEvents(events);
        return removed;
    }

    // ============ FILTER METHODS ============

    // Filter by category
    public List<Event> filterByCategory(String category) {
        return events.stream()
                .filter(e -> e.getCategory().equalsIgnoreCase(category))
                .collect(Collectors.toList());
    }

    // Filter by date range
    public List<Event> filterByDateRange(LocalDate startDate, LocalDate endDate) {
        return events.stream()
                .filter(e -> !e.getEventDate().isBefore(startDate) && !e.getEventDate().isAfter(endDate))
                .collect(Collectors.toList());
    }

    // Filter by price range (using minimum price)
    public List<Event> filterByPriceRange(double minPrice, double maxPrice) {
        return events.stream()
                .filter(e -> e.getMinimumPrice() >= minPrice && e.getMinimumPrice() <= maxPrice)
                .collect(Collectors.toList());
    }

    // Search by name (case-insensitive, partial match)
    public List<Event> searchByName(String keyword) {
        return events.stream()
                .filter(e -> e.getName().toLowerCase().contains(keyword.toLowerCase()))
                .collect(Collectors.toList());
    }

    // Filter early bird deals only
    public List<Event> filterEarlyBirdDeals() {
        return events.stream()
                .filter(Event::isEarlyBirdEligible)
                .collect(Collectors.toList());
    }

    // Get all unique categories
    public List<String> getAllCategories() {
        return events.stream()
                .map(Event::getCategory)
                .distinct()
                .sorted()
                .collect(Collectors.toList());
    }

    // Sort events by date (ascending)
    public List<Event> sortByDate() {
        return events.stream()
                .sorted(Comparator.comparing(Event::getEventDate))
                .collect(Collectors.toList());
    }

    // Sort events by price (ascending)
    public List<Event> sortByPrice() {
        return events.stream()
                .sorted(Comparator.comparing(Event::getMinimumPrice))
                .collect(Collectors.toList());
    }

    // Get available events (with seats remaining)
    public List<Event> getAvailableEvents() {
        return events.stream()
                .filter(e -> e.getAvailableSeats() > 0)
                .collect(Collectors.toList());
    }
}