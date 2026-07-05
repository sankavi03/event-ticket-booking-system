
package models;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.*;

/**
 * Booking model used by BookingService and Persistence.
 */
public class Booking {
    private String bookingId;
    private String eventName;
    private String eventId;
    private double totalPrice;
    private List<BookedSeat> bookedSeats; // Multiple seats
    private LocalDateTime bookingTime;

    // Constructor for single seat (backward compatibility)
    public Booking(String bookingId, String eventName, String eventId, double price, String seatType) {
        this.bookingId = bookingId;
        this.eventName = eventName;
        this.eventId = eventId;
        this.totalPrice = price;
        this.bookedSeats = new ArrayList<>();
        if (seatType != null && !seatType.equals("N/A")) {
            this.bookedSeats.add(new BookedSeat("1", seatType, true, price));
        }
        this.bookingTime = LocalDateTime.now();
    }

    // Constructor for multiple seats
    public Booking(String bookingId, String eventName, String eventId, List<BookedSeat> seats, double totalPrice) {
        this.bookingId = bookingId;
        this.eventName = eventName;
        this.eventId = eventId;
        this.bookedSeats = seats != null ? seats : new ArrayList<>();
        this.totalPrice = totalPrice;
        this.bookingTime = LocalDateTime.now();
    }

    // Getters
    public String getBookingId() { return bookingId; }
    public String getEventName() { return eventName; }
    public String getEventId() { return eventId; }
    public double getPrice() { return totalPrice; }
    public double getTotalPrice() { return totalPrice; }
    public List<BookedSeat> getBookedSeats() { return bookedSeats; }
    public LocalDateTime getBookingTime() { return bookingTime; }

    // Setters (used by Persistence when loading)
    public void setBookingTime(LocalDateTime bookingTime) { this.bookingTime = bookingTime; }
    public void setBookedSeats(List<BookedSeat> bookedSeats) { this.bookedSeats = bookedSeats; }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Booking #").append(bookingId).append(" - ").append(eventName).append("\n");
        sb.append("Total: ").append(String.format("%.2f", totalPrice)).append("\n");
        if (bookedSeats != null && !bookedSeats.isEmpty()) {
            sb.append("Seats:\n");
            for (BookedSeat s : bookedSeats) {
                sb.append("  ").append(s.toString()).append("\n");
            }
        }
        return sb.toString();
    }

    // Inner class representing a seat that was booked
    public static class BookedSeat {
        private String seatId;
        private String seatType;
        private boolean booked;
        private double price;

        public BookedSeat(String seatId, String seatType, double price) {
            this(seatId, seatType, true, price);
        }

        // Added constructor with booked flag to match Persistence usage
        public BookedSeat(String seatId, String seatType, boolean booked, double price) {
            this.seatId = seatId;
            this.seatType = seatType;
            this.booked = booked;
            this.price = price;
        }

        public String getSeatId() { return seatId; }
        public String getSeatType() { return seatType; }
        public boolean isBooked() { return booked; }
        public void setBooked(boolean booked) { this.booked = booked; }
        public double getPrice() { return price; }

        @Override
        public String toString() {
            return seatId + " (" + seatType + ") - " + String.format("%.2f", price);
        }
    }
}
