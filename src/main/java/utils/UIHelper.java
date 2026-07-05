package utils;

import java.time.format.DateTimeFormatter;

import models.*;
import java.util.List;
import java.util.Map;

public class UIHelper {
    
    // ANSI Color Codes - BOLD & BRIGHT
    public static final String RESET = "\u001B[0m";
    public static final String BOLD = "\u001B[1m";
    
    // Bold Bright Colors
    public static final String RED = "\u001B[1;91m";
    public static final String GREEN = "\u001B[1;92m";
    public static final String YELLOW = "\u001B[1;93m";
    public static final String BLUE = "\u001B[1;94m";
    public static final String MAGENTA = "\u001B[1;95m";
    public static final String CYAN = "\u001B[1;96m";
    public static final String WHITE = "\u001B[1;97m";
    
    // Box Drawing Characters
    private static final String H_LINE = "=";
    private static final String V_LINE = "|";
    private static final String CORNER_TL = "+";
    private static final String CORNER_TR = "+";
    private static final String CORNER_BL = "+";
    private static final String CORNER_BR = "+";
    private static final String T_DOWN = "+";
    private static final String T_UP = "+";
    private static final String T_RIGHT = "+";
    private static final String T_LEFT = "+";
    private static final String CROSS = "+";

    // Clear screen (works on most terminals)
    public static void clearScreen() {
        System.out.print("\033[H\033[2J");
        System.out.flush();
    }

    // Print colored text
    public static void print(String color, String text) {
        System.out.print(color + text + RESET);
    }

    public static void println(String color, String text) {
        System.out.println(color + text + RESET);
    }

    // Create horizontal line
    private static String hLine(int length) {
        return H_LINE.repeat(length);
    }

    // Center text in a given width
    private static String centerText(String text, int width) {
        int padding = (width - text.length()) / 2;
        int rightPadding = width - text.length() - padding;
        return " ".repeat(Math.max(0, padding)) + text + " ".repeat(Math.max(0, rightPadding));
    }

    // Pad text to right
    private static String padRight(String text, int width) {
        if (text.length() >= width) return text.substring(0, width);
        return text + " ".repeat(width - text.length());
    }

    // ========== MAIN MENU ==========
    public static void showMainMenu() {
        int width = 50;
        println(CYAN, "\n" + CORNER_TL + hLine(width) + CORNER_TR);
        println(CYAN, V_LINE + centerText("EVENT BOOKING SYSTEM", width) + V_LINE);
        println(CYAN, V_LINE + centerText("Your Complete Ticketing Partner", width) + V_LINE);
        println(CYAN, T_RIGHT + hLine(width) + T_LEFT);
        println(WHITE, V_LINE + "                                                  " + V_LINE);
        println(WHITE, V_LINE + "  [1] User Portal                                 " + V_LINE);
        println(WHITE, V_LINE + "  [2] Admin Panel                                 " + V_LINE);
        println(WHITE, V_LINE + "  [0] Exit Application                            " + V_LINE);
        println(WHITE, V_LINE + "                                                  " + V_LINE);
        println(CYAN, CORNER_BL + hLine(width) + CORNER_BR);
        print(YELLOW, "Enter choice: ");
    }

    // ========== USER MENU ==========
    public static void showUserMenu(double walletBalance) {
        int width = 50;
        println(CYAN, "\n" + CORNER_TL + hLine(width) + CORNER_TR);
        println(CYAN, V_LINE + centerText("USER DASHBOARD", width) + V_LINE);
        println(GREEN, V_LINE + centerText("Wallet: Rs." + String.format("%.2f", walletBalance), width) + V_LINE);
        println(CYAN, T_RIGHT + hLine(width) + T_LEFT);
        println(WHITE, V_LINE + "                                                   " + V_LINE);
        println(WHITE, V_LINE + "  [1] Browse All Events                            " + V_LINE);
        println(WHITE, V_LINE + "  [2] Search & Filter Events                       " + V_LINE);
        println(WHITE, V_LINE + "  [3] Book Tickets                                 " + V_LINE);
        println(WHITE, V_LINE + "  [4] My Bookings                                  " + V_LINE);
        println(WHITE, V_LINE + "  [5] Recharge Wallet                              " + V_LINE);
        println(WHITE, V_LINE + "  [0] Logout                                       " + V_LINE);
        println(WHITE, V_LINE + "                                                   " + V_LINE);
        println(CYAN, CORNER_BL + hLine(width) + CORNER_BR);
        print(YELLOW, "Enter choice: ");
    }

    // ========== FILTER MENU ==========
    public static void showFilterMenu() {
        int width = 50;
        println(CYAN, "\n" + CORNER_TL + hLine(width) + CORNER_TR);
        println(CYAN, V_LINE + centerText("FILTER & SEARCH EVENTS", width) + V_LINE);
        println(CYAN, T_RIGHT + hLine(width) + T_LEFT);
        println(WHITE, V_LINE + "                                                   " + V_LINE);
        println(WHITE, V_LINE + "  [1] Filter by Category                           " + V_LINE);
        println(WHITE, V_LINE + "  [2] Filter by Date Range                         " + V_LINE);
        println(WHITE, V_LINE + "  [3] Filter by Price Range                        " + V_LINE);
        println(WHITE, V_LINE + "  [4] Search by Name                               " + V_LINE);
        println(WHITE, V_LINE + "  [5] Show Early Bird Deals Only                   " + V_LINE);
        println(WHITE, V_LINE + "  [6] Clear Filters (Show All)                     " + V_LINE);
        println(WHITE, V_LINE + "  [0] Back                                         " + V_LINE);
        println(WHITE, V_LINE + "                                                   " + V_LINE);
        println(CYAN, CORNER_BL + hLine(width) + CORNER_BR);
        print(YELLOW, "Enter choice: ");
    }

    // ========== ADMIN MENU ==========
    public static void showAdminMenu() {
        int width = 50;
        println(CYAN, "\n" + CORNER_TL + hLine(width) + CORNER_TR);
        println(CYAN, V_LINE + centerText("ADMIN CONTROL PANEL", width) + V_LINE);
        println(CYAN, T_RIGHT + hLine(width) + T_LEFT);
        println(WHITE, V_LINE + "                                                   " + V_LINE);
        println(WHITE, V_LINE + "  [1] Add New Event                                " + V_LINE);
        println(WHITE, V_LINE + "  [2] View All Events                              " + V_LINE);
        println(WHITE, V_LINE + "  [3] Delete Event                                 " + V_LINE);
        println(WHITE, V_LINE + "  [4] View All Bookings                            " + V_LINE);
        println(WHITE, V_LINE + "  [0] Logout                                       " + V_LINE);
        println(WHITE, V_LINE + "                                                   " + V_LINE);
        println(CYAN, CORNER_BL + hLine(width) + CORNER_BR);
        print(YELLOW, "Enter choice: ");
    }

    // ========== DISPLAY EVENTS TABLE ==========
    public static void displayEventsTable(List<Event> events) {
        if (events.isEmpty()) {
            println(RED, "\n[!] No events found!");
            return;
        }

        println(CYAN, "\n" + CORNER_TL + hLine(90) + CORNER_TR);
        println(CYAN, V_LINE + centerText("AVAILABLE EVENTS", 90) + V_LINE);
        println(CYAN, T_RIGHT + hLine(5) + T_DOWN + hLine(20) + T_DOWN + hLine(10) + T_DOWN + hLine(12) + T_DOWN + hLine(10) + T_DOWN + hLine(30) + T_LEFT);
        
        String header = String.format("%s %-4s %s %-19s %s %-9s %s %-11s %s %-9s %s %-29s %s",
            CYAN + V_LINE, "ID", V_LINE, "NAME", V_LINE, "CATEGORY", V_LINE, "DATE", V_LINE, "SEATS", V_LINE, "PRICE FROM", V_LINE + RESET);
        println("", header);
        
        println(CYAN, T_RIGHT + hLine(5) + CROSS + hLine(20) + CROSS + hLine(10) + CROSS + hLine(12) + CROSS + hLine(10) + CROSS + hLine(30) + T_LEFT);

        for (Event e : events) {
            String id = padRight(e.getId(), 4);
            String name = padRight(e.getName().length() > 19 ? e.getName().substring(0, 16) + "..." : e.getName(), 19);
            String category = padRight(e.getCategory(), 9);
            String date = padRight(e.getFormattedDateShort(), 11);
            String seats = padRight(String.valueOf(e.getAvailableSeats()), 9);
            
            String priceStr = String.format("Rs.%.2f", e.getMinimumPrice());
            if (e.isEarlyBirdEligible()) {
                priceStr += " [EB]";
            }
            String price = padRight(priceStr, 29);

            String row = String.format("%s %s %s %s %s %s %s %s %s %s %s %s %s",
                WHITE + V_LINE, id, V_LINE, name, V_LINE, category, V_LINE, date, V_LINE, seats, V_LINE, 
                (e.isEarlyBirdEligible() ? GREEN : WHITE) + price, V_LINE + RESET);
            println("", row);
        }

        println(CYAN, CORNER_BL + hLine(5) + T_UP + hLine(20) + T_UP + hLine(10) + T_UP + hLine(12) + T_UP + hLine(10) + T_UP + hLine(30) + CORNER_BR);
        
        // Legend
        println(GREEN, "[EB] = Early Bird Discount Available!");
    }

    // ========== DISPLAY EVENT DETAILS ==========
    public static void displayEventDetails(Event event) {
        int width = 55;
        println(CYAN, "\n" + CORNER_TL + hLine(width) + CORNER_TR);
        println(CYAN, V_LINE + centerText("EVENT DETAILS", width) + V_LINE);
        println(CYAN, T_RIGHT + hLine(width) + T_LEFT);
        
        println(WHITE, V_LINE + " Event ID     : " + padRight(event.getId(), 38) + V_LINE);
        println(WHITE, V_LINE + " Name         : " + padRight(event.getName(), 38) + V_LINE);
        println(WHITE, V_LINE + " Category     : " + padRight(event.getCategory(), 38) + V_LINE);
        println(WHITE, V_LINE + " Date         : " + padRight(event.getFormattedDate(), 38) + V_LINE);
        println(WHITE, V_LINE + " Available    : " + padRight(event.getAvailableSeats() + "/" + event.getTotalSeats() + " seats", 38) + V_LINE);
        
        // Show artist/director if applicable
        if (event instanceof ConcertEvent) {
            println(WHITE, V_LINE + " Artist       : " + padRight(((ConcertEvent) event).getArtist(), 38) + V_LINE);
        } else if (event instanceof MovieEvent) {
            println(WHITE, V_LINE + " Director     : " + padRight(((MovieEvent) event).getDirector(), 38) + V_LINE);
        }
        
        println(CYAN, T_RIGHT + hLine(width) + T_LEFT);
        println(YELLOW, V_LINE + centerText("SEAT AVAILABILITY", width) + V_LINE);
        println(CYAN, T_RIGHT + hLine(width) + T_LEFT);

        displaySeatAvailability("Regular", event.getAvailableSeatsCountByType("Regular"), event.calculatePrice("regular"), 
                               event.getBasePrice("regular"), event.getDiscountAmount("regular"), width);
        displaySeatAvailability("Premium", event.getAvailableSeatsCountByType("Premium"), event.calculatePrice("premium"), 
                               event.getBasePrice("premium"), event.getDiscountAmount("premium"), width);
        displaySeatAvailability("VIP", event.getAvailableSeatsCountByType("VIP"), event.calculatePrice("vip"), 
                               event.getBasePrice("vip"), event.getDiscountAmount("vip"), width);
        
        println(CYAN, CORNER_BL + hLine(width) + CORNER_BR);
    }

    private static void displaySeatAvailability(String type, int available, double finalPrice, double basePrice, double discount, int width) {
        String option = String.format("  %-8s - %3d seats - Rs.%-8.2f", type, available, finalPrice);
        if (discount > 0) {
            option += String.format(" (Save Rs.%.2f!)", discount);
            println(available > 0 ? GREEN : RED, V_LINE + padRight(option, width - 1) + V_LINE);
        } else {
            println(available > 0 ? WHITE : RED, V_LINE + padRight(option, width - 1) + V_LINE);
        }
    }

    // ========== SEAT MAP VISUALIZATION ==========
    public static void displaySeatMap(Event event) {
        Map<String, Event.Seat> seatMap = event.getSeatMap();
        int seatsPerRow = event.getSeatsPerRow();
        
        int width = (seatsPerRow * 4) + 10;
        println(CYAN, "\n" + CORNER_TL + hLine(width) + CORNER_TR);
        println(CYAN, V_LINE + centerText("SEAT MAP - " + event.getName(), width) + V_LINE);
        println(CYAN, CORNER_BL + hLine(width) + CORNER_BR);
        
        char currentRow = 'A';
        int regularRows = event.getRegularRows();
        int premiumRows = event.getPremiumRows();
        int vipRows = event.getVipRows();
        
        // Regular Section
        if (regularRows > 0) {
            println(YELLOW, "\nREGULAR SECTION (Rows " + currentRow + "-" + (char)(currentRow + regularRows - 1) + ")");
            print(CYAN, "   ");
            for (int i = 1; i <= seatsPerRow; i++) {
                print(CYAN, String.format("%-4d", i));
            }
            println("", "");
            
            for (int r = 0; r < regularRows; r++) {
                print(CYAN, currentRow + "  ");
                for (int s = 1; s <= seatsPerRow; s++) {
                    String seatId = currentRow + String.valueOf(s);
                    Event.Seat seat = seatMap.get(seatId);
                    if (seat != null) {
                        if (seat.isBooked()) {
                            print(RED, "[X] ");
                        } else {
                            print(GREEN, "[O] ");
                        }
                    } else {
                        print(WHITE, "    ");
                    }
                }
                println("", "");
                currentRow++;
            }
        }
        
        // Premium Section
        if (premiumRows > 0) {
            println(YELLOW, "\nPREMIUM SECTION (Rows " + currentRow + "-" + (char)(currentRow + premiumRows - 1) + ")");
            print(CYAN, "   ");
            for (int i = 1; i <= seatsPerRow; i++) {
                print(CYAN, String.format("%-4d", i));
            }
            println("", "");
            
            for (int r = 0; r < premiumRows; r++) {
                print(CYAN, currentRow + "  ");
                for (int s = 1; s <= seatsPerRow; s++) {
                    String seatId = currentRow + String.valueOf(s);
                    Event.Seat seat = seatMap.get(seatId);
                    if (seat != null) {
                        if (seat.isBooked()) {
                            print(RED, "[X] ");
                        } else {
                            print(GREEN, "[O] ");
                        }
                    } else {
                        print(WHITE, "    ");
                    }
                }
                println("", "");
                currentRow++;
            }
        }
        
        // VIP Section
        if (vipRows > 0) {
            println(YELLOW, "\nVIP SECTION (Rows " + currentRow + "-" + (char)(currentRow + vipRows - 1) + ")");
            print(CYAN, "   ");
            for (int i = 1; i <= seatsPerRow; i++) {
                print(CYAN, String.format("%-4d", i));
            }
            println("", "");
            
            for (int r = 0; r < vipRows; r++) {
                print(CYAN, currentRow + "  ");
                for (int s = 1; s <= seatsPerRow; s++) {
                    String seatId = currentRow + String.valueOf(s);
                    Event.Seat seat = seatMap.get(seatId);
                    if (seat != null) {
                        if (seat.isBooked()) {
                            print(RED, "[X] ");
                        } else {
                            print(GREEN, "[O] ");
                        }
                    } else {
                        print(WHITE, "    ");
                    }
                }
                println("", "");
                currentRow++;
            }
        }
        
        // Legend
        println(CYAN, "\n" + CORNER_TL + hLine(40) + CORNER_TR);
        println(WHITE, V_LINE + "  Legend:                                " + V_LINE);
        print(WHITE, V_LINE + "  ");
        print(GREEN, "[O]");
        print(WHITE, " Available  ");
        print(RED, "[X]");
        println(WHITE, " Booked                " + V_LINE);
        println(CYAN, CORNER_BL + hLine(40) + CORNER_BR);
    }

    // ========== BOOKING SUMMARY (Multiple Seats) ==========
    public static void displayBookingSummary(Event event, List<Booking.BookedSeat> bookedSeats, double totalPrice, double walletBefore, double walletAfter) {
        int width = 60;
        println(CYAN, "\n" + CORNER_TL + hLine(width) + CORNER_TR);
        println(CYAN, V_LINE + centerText("BOOKING SUMMARY", width) + V_LINE);
        println(CYAN, T_RIGHT + hLine(width) + T_LEFT);
        
        println(WHITE, V_LINE + " Event      : " + padRight(event.getName(), 45) + V_LINE);
        
        if (event instanceof ConcertEvent) {
            println(WHITE, V_LINE + " Artist     : " + padRight(((ConcertEvent) event).getArtist(), 45) + V_LINE);
        } else if (event instanceof MovieEvent) {
            println(WHITE, V_LINE + " Director   : " + padRight(((MovieEvent) event).getDirector(), 45) + V_LINE);
        }
        
        println(WHITE, V_LINE + " Date       : " + padRight(event.getFormattedDate(), 45) + V_LINE);
        
        println(CYAN, T_RIGHT + hLine(width) + T_LEFT);
        println(YELLOW, V_LINE + centerText("BOOKED SEATS", width) + V_LINE);
        println(CYAN, T_RIGHT + hLine(width) + T_LEFT);
        
        for (Booking.BookedSeat seat : bookedSeats) {
            String seatInfo = String.format(" %s - %s - Rs.%.2f", 
                padRight(seat.getSeatId(), 5), 
                padRight(seat.getSeatType(), 10), 
                seat.getPrice());
            println(GREEN, V_LINE + padRight(seatInfo, width - 1) + V_LINE);
        }
        
        println(CYAN, V_LINE + hLine(width) + V_LINE);
        println(YELLOW, V_LINE + " Total Tickets : " + padRight(String.valueOf(bookedSeats.size()), 42) + V_LINE);
        println(YELLOW, V_LINE + " Total Price   : " + padRight(String.format("Rs.%.2f", totalPrice), 42) + V_LINE);
        println(CYAN, T_RIGHT + hLine(width) + T_LEFT);
        println(WHITE, V_LINE + " Wallet Before : " + padRight(String.format("Rs.%.2f", walletBefore), 42) + V_LINE);
        println(GREEN, V_LINE + " Wallet After  : " + padRight(String.format("Rs.%.2f", walletAfter), 42) + V_LINE);
        println(CYAN, CORNER_BL + hLine(width) + CORNER_BR);
    }

    // ========== DISPLAY BOOKINGS ==========
    public static void displayBookingsTable(List<Booking> bookings) {
        if (bookings.isEmpty()) {
            println(YELLOW, "\n[!] You have no bookings yet!");
            return;
        }

        println(CYAN, "\n" + CORNER_TL + hLine(110) + CORNER_TR);
        println(CYAN, V_LINE + centerText("YOUR BOOKINGS", 110) + V_LINE);
        println(CYAN, T_RIGHT + hLine(38) + T_DOWN + hLine(20) + T_DOWN + hLine(8) + T_DOWN + hLine(20) + T_DOWN + hLine(12) + T_DOWN + hLine(10) + T_LEFT);
        
        String header = String.format("%s %-37s %s %-19s %s %-7s %s %-19s %s %-11s %s %-9s %s",
            CYAN + V_LINE, "BOOKING ID", V_LINE, "EVENT", V_LINE, "TICKETS", V_LINE, "SEATS", V_LINE, "PRICE", V_LINE, "BOOKED ON", V_LINE + RESET);
        println("", header);
        
        println(CYAN, T_RIGHT + hLine(38) + CROSS + hLine(20) + CROSS + hLine(8) + CROSS + hLine(20) + CROSS + hLine(12) + CROSS + hLine(10) + T_LEFT);

        double total = 0;
        for (Booking b : bookings) {
            String bookingId = padRight(b.getBookingId().substring(0, Math.min(36, b.getBookingId().length())), 37);
            String eventName = padRight(b.getEventName().length() > 19 ? b.getEventName().substring(0, 16) + "..." : b.getEventName(), 19);
            String tickets = padRight(String.valueOf(b.getBookedSeats() == null ? 0 : b.getBookedSeats().size()), 7);
            String seatType = "N/A";
            if (b.getBookedSeats() != null && !b.getBookedSeats().isEmpty()) {
                String firstType = b.getBookedSeats().get(0).getSeatType();
                boolean allSame = true;
                for (int ii = 1; ii < b.getBookedSeats().size(); ii++) {
                    if (!b.getBookedSeats().get(ii).getSeatType().equals(firstType)) { allSame = false; break; }
                }
                seatType = allSame ? firstType : "Multiple";
            }
            seatType = padRight(seatType.length() > 19 ? seatType.substring(0, 16) + "..." : seatType, 19);
            String price = padRight(String.format("Rs.%.2f", b.getPrice()), 11);
            String bookingTime = padRight((b.getBookingTime() == null ? "N/A" : b.getBookingTime().format(DateTimeFormatter.ofPattern("yyyy-MM-dd"))), 9);
String row = String.format("%s %s %s %s %s %s %s %s %s %s %s %s %s",
                WHITE + V_LINE, bookingId, V_LINE, eventName, V_LINE, tickets, V_LINE, seatType, V_LINE, price, V_LINE, bookingTime, V_LINE + RESET);
            println("", row);
            total += b.getPrice();
        }

        println(CYAN, CORNER_BL + hLine(38) + T_UP + hLine(20) + T_UP + hLine(8) + T_UP + hLine(20) + T_UP + hLine(12) + T_UP + hLine(10) + CORNER_BR);
        println(GREEN, String.format("\nTotal Bookings: %d | Total Spent: Rs.%.2f", bookings.size(), total));
    }

    // ========== SHOPPING CART DISPLAY ==========
    public static void displayCart(List<Booking.BookedSeat> cart, double total) {
        int width = 60;
        println(CYAN, "\n" + CORNER_TL + hLine(width) + CORNER_TR);
        println(CYAN, V_LINE + centerText("YOUR CART", width) + V_LINE);
        println(CYAN, T_RIGHT + hLine(width) + T_LEFT);
        
        if (cart.isEmpty()) {
            println(YELLOW, V_LINE + centerText("Cart is empty", width) + V_LINE);
        } else {
            for (int i = 0; i < cart.size(); i++) {
                Booking.BookedSeat seat = cart.get(i);
                String item = String.format(" [%d] %s - %s - Rs.%.2f", 
                    i + 1,
                    padRight(seat.getSeatId(), 5), 
                    padRight(seat.getSeatType(), 10), 
                    seat.getPrice());
                println(WHITE, V_LINE + padRight(item, width - 1) + V_LINE);
            }
            println(CYAN, V_LINE + hLine(width) + V_LINE);
            println(YELLOW, V_LINE + " Total: Rs." + padRight(String.format("%.2f", total), 46) + V_LINE);
        }
        
        println(CYAN, CORNER_BL + hLine(width) + CORNER_BR);
    }

    // ========== SUCCESS/ERROR MESSAGES ==========
    public static void showSuccess(String message) {
        println(GREEN, "\n[✓] " + message);
    }

    public static void showError(String message) {
        println(RED, "\n[✗] " + message);
    }

    public static void showWarning(String message) {
        println(YELLOW, "\n[!] " + message);
    }

    public static void showInfo(String message) {
        println(CYAN, "\n[i] " + message);
    }

    // ========== LOADING ANIMATION ==========
    public static void showLoading(String message) throws InterruptedException {
        print(CYAN, message);
        for (int i = 0; i < 3; i++) {
            Thread.sleep(300);
            print(CYAN, ".");
        }
        println("", "");
    }

    // ========== CONFIRMATION PROMPT ==========
    public static void showConfirmationPrompt(String message) {
        print(YELLOW, message + " (yes/no): ");
    }

    // ========== EXIT MESSAGE ==========
    public static void showExitMessage() {
        int width = 50;
        println(CYAN, "\n" + CORNER_TL + hLine(width) + CORNER_TR);
        println(GREEN, V_LINE + centerText("Thank you for using our service!", width) + V_LINE);
        println(CYAN, V_LINE + centerText("See you again soon!", width) + V_LINE);
        println(CYAN, CORNER_BL + hLine(width) + CORNER_BR + "\n");
    }

    // ========== SECTION HEADER ==========
    public static void showSectionHeader(String title) {
        int width = 50;
        println(CYAN, "\n" + CORNER_TL + hLine(width) + CORNER_TR);
        println(CYAN, V_LINE + centerText(title, width) + V_LINE);
        println(CYAN, CORNER_BL + hLine(width) + CORNER_BR);
    }
}