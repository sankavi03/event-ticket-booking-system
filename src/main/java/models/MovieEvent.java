package models;

import java.time.LocalDate;

public class MovieEvent extends Event {
    private String director;

    public MovieEvent(String id, String name, int totalSeats,
                      double regularPrice, double premiumPrice, double vipPrice,
                      LocalDate eventDate, int earlyBirdDays, double earlyBirdDiscount,
                      String director) {
        super(id, name, "Movie", totalSeats,
              regularPrice, premiumPrice, vipPrice,
              eventDate, earlyBirdDays, earlyBirdDiscount);
        this.director = director;
    }

    public String getDirector() {
        return director;
    }

    @Override
    public String toString() {
        return super.toString() + " | Director: " + director;
    }
}