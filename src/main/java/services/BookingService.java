package services;

import models.*;
import utils.Persistence;
import java.util.*;
import java.util.stream.Collectors;

public class BookingService {
    private final List<Booking> bookings = new ArrayList<>();

    public BookingService() {
        List<Booking> loaded = Persistence.loadBookings();
        if (!loaded.isEmpty()) bookings.addAll(loaded);
    }

    // Book an event with seat type and return the booking record
    public Booking bookEvent(Event event, double finalPrice, String seatType) {
        if (event.bookSeat()) {
            Booking booking = new Booking(
                UUID.randomUUID().toString(),  // unique booking ID
                event.getName(),
                event.getId(),
                finalPrice,
                seatType
            );
            bookings.add(booking);
            return booking;
        }
        return null;
    }

    // Retrieve all user bookings
    public List<Booking> getAllBookings() {
        return new ArrayList<>(bookings);
    }

    // View a booking by its ID
    public Optional<Booking> findBookingById(String id) {
        return bookings.stream()
                .filter(b -> b.getBookingId().equals(id))
                .findFirst();
    }

    // Cancel booking
    public boolean cancelBooking(String bookingId) {
        Optional<Booking> bookingOpt = findBookingById(bookingId);
        if (bookingOpt.isPresent()) {
            bookings.remove(bookingOpt.get());
            return true;
        }
        return false;
    }

    // Get bookings for a specific event
    public List<Booking> getBookingsByEventId(String eventId) {
        return bookings.stream()
                .filter(b -> b.getEventId().equals(eventId))
                .collect(Collectors.toList());
    }

    // Get total spending
    public double getTotalSpent() {
        return bookings.stream()
                .mapToDouble(Booking::getPrice)
                .sum();
    }

    // Get booking count
    public int getBookingCount() {
        return bookings.size();
    }

    // Get bookings sorted by date (most recent first)
    public List<Booking> getBookingsSortedByDate() {
        return bookings.stream()
                .sorted(Comparator.comparing(Booking::getBookingTime).reversed())
                .collect(Collectors.toList());
    }

    public Booking bookMultipleSeats(Event event, List<Booking.BookedSeat> seats, double totalPrice) {
    Booking booking = new Booking(
        UUID.randomUUID().toString(),
        event.getName(),
        event.getId(),
        seats,
        totalPrice
    );
    bookings.add(booking);
    return booking;
}

public double getRevenueByEvent(String eventId) {
    return bookings.stream()
            .filter(b -> b.getEventId().equals(eventId))
            .mapToDouble(Booking::getPrice)
            .sum();
}

public double getTotalRevenue() {
    return bookings.stream()
            .mapToDouble(Booking::getPrice)
            .sum();
}
}