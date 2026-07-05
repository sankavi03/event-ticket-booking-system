package models;

import java.time.LocalDate;

public class GenericEvent extends Event {
    public GenericEvent(String eventId, String name, String category, int totalSeats,
                        double regularPrice, double premiumPrice, double vipPrice,
                        LocalDate eventDate, int earlyBirdDays, double earlyBirdDiscount) {
        super(eventId, name, category, totalSeats,
              regularPrice, premiumPrice, vipPrice,
              eventDate, earlyBirdDays, earlyBirdDiscount);
    }

    @Override
    public String toString() {
        return "[" + getId() + "] " + getName() + " (" + getCategory() + ")" +
               " | Seats: " + getBookedSeats() + "/" + getTotalSeats() +
               " | Regular: " + calculatePrice("regular") +
               " | Premium: " + calculatePrice("premium") +
               " | VIP: " + calculatePrice("vip");
    }
}