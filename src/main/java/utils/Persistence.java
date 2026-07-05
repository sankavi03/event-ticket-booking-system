
package utils;

import models.*;
import java.io.*;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.*;

/**
 * Simple CSV-based persistence for Events, Bookings and Users.
 * Files are written to the working directory: events.csv, bookings.csv, users.csv
 *
 * Note: This class avoids adding external dependencies.
 */
public class Persistence {
    private static final String EVENTS_FILE = "events.csv";
    private static final String BOOKINGS_FILE = "bookings.csv";
    private static final String USERS_FILE = "users.csv";
    private static final DateTimeFormatter DATE_FMT = DateTimeFormatter.ISO_LOCAL_DATE;
    private static final DateTimeFormatter DATETIME_FMT = DateTimeFormatter.ISO_LOCAL_DATE_TIME;

    // Events CSV header:
    // id,name,category,totalSeats,bookedSeats,regularPrice,premiumPrice,vipPrice,eventDate
    public static List<Event> loadEvents() {
        List<Event> list = new ArrayList<>();
        File f = new File(EVENTS_FILE);
        if (!f.exists()) return list;
        try (BufferedReader br = new BufferedReader(new FileReader(f))) {
            String line;
            while ((line = br.readLine()) != null) {
                if (line.trim().isEmpty()) continue;
                String[] parts = split(line);
                if (parts.length < 9) continue;
                String id = parts[0];
                String name = parts[1];
                String category = parts[2];
                int totalSeats = Integer.parseInt(parts[3]);
                int bookedSeats = Integer.parseInt(parts[4]);
                double regular = Double.parseDouble(parts[5]);
                double premium = Double.parseDouble(parts[6]);
                double vip = Double.parseDouble(parts[7]);
                LocalDate date = LocalDate.parse(parts[8], DATE_FMT);
                Event e = new Event(id, name, category, totalSeats, regular, premium, vip, date, 0, 0.0);
                // set booked seats (mark seats as booked by calling bookSeat repeatedly)
                for (int i = 0; i < bookedSeats; i++) {
                    e.bookSeat();
                }
                list.add(e);
            }
        } catch (Exception ex) {
            System.err.println("Failed to load events: " + ex.getMessage());
        }
        return list;
    }

    public static void saveEvents(List<Event> events) {
        // Merge incoming events with existing persisted events (by id)
        Map<String, Event> map = new LinkedHashMap<>();
        // load existing
        List<Event> existing = loadEvents();
        for (Event e : existing) map.put(e.getId(), e);
        for (Event e : events) {
            if (e == null) continue;
            map.put(e.getId(), e);
        }
        try (PrintWriter pw = new PrintWriter(new FileWriter(EVENTS_FILE))) {
            for (Event e : map.values()) {
                String[] parts = new String[] {
                    escape(e.getId()),
                    escape(e.getName()),
                    escape(e.getCategory()),
                    String.valueOf(e.getTotalSeats()),
                    String.valueOf(e.getBookedSeats()),
                    String.valueOf(e.getRegularPrice()),
                    String.valueOf(e.getPremiumPrice()),
                    String.valueOf(e.getVipPrice()),
                    e.getEventDate().format(DATE_FMT)
                };
                pw.println(String.join(",", parts));
            }
        } catch (Exception ex) {
            System.err.println("Failed to save events: " + ex.getMessage());
        }
    }

    // Bookings CSV header:
    // bookingId,eventName,eventId,totalPrice,bookingTime,bookedSeatsSerialized
    // bookedSeatsSerialized is semicolon-separated seatId|seatType|price items
    public static List<Booking> loadBookings() {
        List<Booking> list = new ArrayList<>();
        File f = new File(BOOKINGS_FILE);
        if (!f.exists()) return list;
        try (BufferedReader br = new BufferedReader(new FileReader(f))) {
            String line;
            while ((line = br.readLine()) != null) {
                if (line.trim().isEmpty()) continue;
                String[] parts = split(line);
                if (parts.length < 6) continue;
                String bookingId = parts[0];
                String eventName = parts[1];
                String eventId = parts[2];
                double totalPrice = Double.parseDouble(parts[3]);
                LocalDateTime time = LocalDateTime.parse(parts[4], DATETIME_FMT);
                String seatsSer = parts[5];
                Booking b = new Booking(bookingId, eventName, eventId, totalPrice, "N/A");
                b.setBookingTime(time);
                if (!seatsSer.isEmpty()) {
                    String[] seatItems = seatsSer.split(";");
                    List<Booking.BookedSeat> seats = new ArrayList<>();
                    for (String s : seatItems) {
                        if (s.trim().isEmpty()) continue;
                        String[] si = s.split("\\|");
                        String seatId = si.length > 0 ? si[0] : "";
                        String seatType = si.length > 1 ? si[1] : "";
                        double price = si.length > 2 ? Double.parseDouble(si[2]) : 0.0;
                        seats.add(new Booking.BookedSeat(seatId, seatType, false, price));
                    }
                    b.setBookedSeats(seats);
                }
                list.add(b);
            }
        } catch (Exception ex) {
            System.err.println("Failed to load bookings: " + ex.getMessage());
        }
        return list;
    }

    public static void saveBookings(List<Booking> bookings) {
        try (PrintWriter pw = new PrintWriter(new FileWriter(BOOKINGS_FILE))) {
            for (Booking b : bookings) {
                StringBuilder sb = new StringBuilder();
                List<Booking.BookedSeat> seats = b.getBookedSeats();
                if (seats != null) {
                    boolean first = true;
                    for (Booking.BookedSeat s : seats) {
                        if (!first) sb.append(";");
                        sb.append(escape(s.getSeatId())).append("|").append(escape(s.getSeatType())).append("|").append(s.getPrice());
                        first = false;
                    }
                }
                String[] parts = new String[] {
                    escape(b.getBookingId()),
                    escape(b.getEventName()),
                    escape(b.getEventId()),
                    String.valueOf(b.getPrice()),
                    b.getBookingTime().format(DATETIME_FMT),
                    sb.toString()
                };
                pw.println(String.join(",", parts));
            }
        } catch (Exception ex) {
            System.err.println("Failed to save bookings: " + ex.getMessage());
        }
    }

    // Users CSV: name,balance
    public static List<User> loadUsers() {
        List<User> list = new ArrayList<>();
        File f = new File(USERS_FILE);
        if (!f.exists()) return list;
        try (BufferedReader br = new BufferedReader(new FileReader(f))) {
            String line;
            while ((line = br.readLine()) != null) {
                if (line.trim().isEmpty()) continue;
                String[] parts = split(line);
                if (parts.length < 2) continue;
                String name = parts[0];
                double bal = Double.parseDouble(parts[1]);
                User u = new User(name, bal);
                list.add(u);
            }
        } catch (Exception ex) {
            System.err.println("Failed to load users: " + ex.getMessage());
        }
        return list;
    }

    public static void saveUsers(List<User> users) {
        try (PrintWriter pw = new PrintWriter(new FileWriter(USERS_FILE))) {
            for (User u : users) {
                String[] parts = new String[] { escape(u.getName()), String.valueOf(u.getWallet().getBalance()) };
                pw.println(String.join(",", parts));
            }
        } catch (Exception ex) {
            System.err.println("Failed to save users: " + ex.getMessage());
        }
    }

    // Helper: basic CSV escaping for commas and newlines
    private static String escape(String s) {
        if (s == null) return "";
        return s.replace(",", "\\,").replace("\n", " ").replace("\r", " ");
    }

    private static String[] split(String line) {
        // naive split handling escaped commas
        List<String> parts = new ArrayList<>();
        StringBuilder cur = new StringBuilder();
        boolean esc = false;
        for (int i = 0; i < line.length(); i++) {
            char c = line.charAt(i);
            if (c == '\\' && i + 1 < line.length() && line.charAt(i+1) == ',') {
                cur.append(',');
                i++; // skip next
                continue;
            }
            if (c == ',') {
                parts.add(cur.toString());
                cur.setLength(0);
            } else {
                cur.append(c);
            }
        }
        parts.add(cur.toString());
        return parts.toArray(new String[0]);
    }
}
