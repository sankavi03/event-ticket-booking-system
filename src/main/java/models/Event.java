package models;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.*;

public class Event {
    private String id;
    private String name;
    private String category;
    private int totalSeats;
    private int bookedSeats = 0;
    private double regularPrice;
    private double premiumPrice;
    private double vipPrice;
    private LocalDate eventDate;
    private int earlyBirdDays;
    private double earlyBirdDiscount;
    
    // Seat tracking
    private Map<String, Seat> seatMap; // Key: "A1", "B5", etc.
    private int regularRows;
    private int premiumRows;
    private int vipRows;
    private int seatsPerRow;

    public Event(String id, String name, String category, int totalSeats,
                 double regularPrice, double premiumPrice, double vipPrice,
                 LocalDate eventDate, int earlyBirdDays, double earlyBirdDiscount) {
        this.id = id;
        this.name = name;
        this.category = category;
        this.totalSeats = totalSeats;
        this.regularPrice = regularPrice;
        this.premiumPrice = premiumPrice;
        this.vipPrice = vipPrice;
        this.eventDate = eventDate;
        this.earlyBirdDays = earlyBirdDays;
        this.earlyBirdDiscount = earlyBirdDiscount;
        
        // Initialize seat layout
        initializeSeats();
    }

    private void initializeSeats() {
        seatMap = new HashMap<>();
        
        // Default layout: 10 seats per row
        seatsPerRow = 10;
        
        // Calculate rows based on total seats
        int totalRows = (int) Math.ceil((double) totalSeats / seatsPerRow);
        
        // Distribute rows: 50% Regular, 30% Premium, 20% VIP
        regularRows = (int) Math.ceil(totalRows * 0.5);
        premiumRows = (int) Math.ceil(totalRows * 0.3);
        vipRows = totalRows - regularRows - premiumRows;
        
        // If distribution results in 0 VIP rows, ensure at least 1
        if (vipRows == 0 && totalRows > 1) {
            vipRows = 1;
            if (premiumRows > 0) premiumRows--;
            else regularRows--;
        }
        
        // Create seats
        char row = 'A';
        int seatCounter = 0;
        
        // Regular section
        for (int r = 0; r < regularRows && seatCounter < totalSeats; r++) {
            for (int s = 1; s <= seatsPerRow && seatCounter < totalSeats; s++) {
                String seatId = row + String.valueOf(s);
                seatMap.put(seatId, new Seat(seatId, "Regular", false));
                seatCounter++;
            }
            row++;
        }
        
        // Premium section
        for (int r = 0; r < premiumRows && seatCounter < totalSeats; r++) {
            for (int s = 1; s <= seatsPerRow && seatCounter < totalSeats; s++) {
                String seatId = row + String.valueOf(s);
                seatMap.put(seatId, new Seat(seatId, "Premium", false));
                seatCounter++;
            }
            row++;
        }
        
        // VIP section
        for (int r = 0; r < vipRows && seatCounter < totalSeats; r++) {
            for (int s = 1; s <= seatsPerRow && seatCounter < totalSeats; s++) {
                String seatId = row + String.valueOf(s);
                seatMap.put(seatId, new Seat(seatId, "VIP", false));
                seatCounter++;
            }
            row++;
        }
    }

    // Getters
    public String getId() { return id; }
    public String getName() { return name; }
    public String getCategory() { return category; }
    public int getTotalSeats() { return totalSeats; }
    public int getBookedSeats() { return bookedSeats; }
    public int getAvailableSeats() { return totalSeats - bookedSeats; }
    public LocalDate getEventDate() { return eventDate; }
    public double getRegularPrice() { return regularPrice; }
    public double getPremiumPrice() { return premiumPrice; }
    public double getVipPrice() { return vipPrice; }
    public int getEarlyBirdDays() { return earlyBirdDays; }
    public double getEarlyBirdDiscount() { return earlyBirdDiscount; }
    public Map<String, Seat> getSeatMap() { return seatMap; }
    public int getRegularRows() { return regularRows; }
    public int getPremiumRows() { return premiumRows; }
    public int getVipRows() { return vipRows; }
    public int getSeatsPerRow() { return seatsPerRow; }

    // Book a single seat (legacy method)
    public boolean bookSeat() {
        if (bookedSeats < totalSeats) {
            bookedSeats++;
            return true;
        }
        return false;
    }

    // Book specific seat by ID
    public boolean bookSeat(String seatId) {
        Seat seat = seatMap.get(seatId);
        if (seat != null && !seat.isBooked()) {
            seat.setBooked(true);
            bookedSeats++;
            return true;
        }
        return false;
    }

    // Book multiple seats by IDs
    public boolean bookSeats(List<String> seatIds) {
        // First check if all seats are available
        for (String seatId : seatIds) {
            Seat seat = seatMap.get(seatId);
            if (seat == null || seat.isBooked()) {
                return false;
            }
        }
        
        // If all available, book them
        for (String seatId : seatIds) {
            bookSeat(seatId);
        }
        return true;
    }

    // Get available seats by type
    public List<Seat> getAvailableSeatsByType(String seatType) {
        List<Seat> available = new ArrayList<>();
        for (Seat seat : seatMap.values()) {
            if (seat.getSeatType().equalsIgnoreCase(seatType) && !seat.isBooked()) {
                available.add(seat);
            }
        }
        return available;
    }

    // Get count of available seats by type
    public int getAvailableSeatsCountByType(String seatType) {
        return (int) seatMap.values().stream()
                .filter(s -> s.getSeatType().equalsIgnoreCase(seatType) && !s.isBooked())
                .count();
    }

    // Calculate price based on seat type and early bird
    public double calculatePrice(String seatType) {
        double price;
        switch (seatType.toLowerCase()) {
            case "premium": price = premiumPrice; break;
            case "vip":     price = vipPrice;     break;
            default:        price = regularPrice; break;
        }
        if (isEarlyBirdEligible()) {
            price = price * (1 - earlyBirdDiscount);
        }
        return price;
    }

    // Check if early bird discount is applicable
    public boolean isEarlyBirdEligible() {
        return LocalDate.now().isBefore(eventDate.minusDays(earlyBirdDays));
    }

    // Get the minimum price (Regular with discount if applicable)
    public double getMinimumPrice() {
        return calculatePrice("regular");
    }

    // Get base price for a seat type (without discount)
    public double getBasePrice(String seatType) {
        switch (seatType.toLowerCase()) {
            case "premium": return premiumPrice;
            case "vip":     return vipPrice;
            default:        return regularPrice;
        }
    }

    // Get discount amount for a seat type
    public double getDiscountAmount(String seatType) {
        if (isEarlyBirdEligible()) {
            return getBasePrice(seatType) * earlyBirdDiscount;
        }
        return 0.0;
    }

    // Get formatted event date
    public String getFormattedDate() {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("MMM dd, yyyy");
        return eventDate.format(formatter);
    }

    // Get formatted event date (short)
    public String getFormattedDateShort() {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
        return eventDate.format(formatter);
    }

    @Override
    public String toString() {
        return "[" + id + "] " + name + " | " + category +
               " | Seats: " + bookedSeats + "/" + totalSeats +
               " | Regular: " + regularPrice +
               " | Premium: " + premiumPrice +
               " | VIP: " + vipPrice +
               " | Date: " + eventDate;
    }

    // Inner class for Seat
    public static class Seat {
        private String seatId;
        private String seatType; // Regular, Premium, VIP
        private boolean booked;

        public Seat(String seatId, String seatType, boolean booked) {
            this.seatId = seatId;
            this.seatType = seatType;
            this.booked = booked;
        }

        public String getSeatId() { return seatId; }
        public String getSeatType() { return seatType; }
        public boolean isBooked() { return booked; }
        public void setBooked(boolean booked) { this.booked = booked; }

        @Override
        public String toString() {
            return seatId + " (" + seatType + ") - " + (booked ? "Booked" : "Available");
        }
    }
}