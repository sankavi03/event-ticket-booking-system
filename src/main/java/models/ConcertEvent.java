package models;

import java.time.LocalDate;

public class ConcertEvent extends Event {
    private String artist;

    public ConcertEvent(String id, String name, int totalSeats,
                        double regularPrice, double premiumPrice, double vipPrice,
                        LocalDate eventDate, int earlyBirdDays, double earlyBirdDiscount,
                        String artist) {
        super(id, name, "Concert", totalSeats,
              regularPrice, premiumPrice, vipPrice,
              eventDate, earlyBirdDays, earlyBirdDiscount);
        this.artist = artist;
    }

    public String getArtist() {
        return artist;
    }

    @Override
    public String toString() {
        return super.toString() + " | Artist: " + artist;
    }
}