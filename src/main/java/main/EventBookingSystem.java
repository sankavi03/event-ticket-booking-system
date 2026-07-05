package main;
import models.*;
import services.*;
import utils.UIHelper;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.*;

public class EventBookingSystem {
    private static Scanner sc = new Scanner(System.in);
    private static EventService eventService = new EventService();
    private static BookingService bookingService = new BookingService();
    private static Wallet wallet = new Wallet(5000.0); // Starting balance
    
    // Authentication
    private static final String ADMIN_PASSWORD = "admin123";
    private static final Map<String, String> USER_CREDENTIALS = new HashMap<>();
    private static String currentUsername = null;
    
    // Static initialization block
    static {
        USER_CREDENTIALS.put("user1", "1234");
        USER_CREDENTIALS.put("user2", "5678");
        USER_CREDENTIALS.put("user3", "abcd");
    }
    
    public static void main(String[] args) {
        // Preload events
        preloadEvents();
        
        // Main loop
        while (true) {
            UIHelper.showMainMenu();
            
            int roleChoice = getIntInput();
            
            if (roleChoice == 0) {
                UIHelper.showExitMessage();
                break;
            }
            
            switch (roleChoice) {
                case 1:
                    userPortal();
                    break;
                case 2:
                    adminPanel();
                    break;
                default:
                    UIHelper.showError("Invalid choice! Please try again.");
            }
        }
        
        sc.close();
    }

    // ==================== USER PORTAL ====================
    private static void userPortal() {
        // User login
        UIHelper.showSectionHeader("USER LOGIN");
        
        System.out.print("\n" + UIHelper.YELLOW + "Username: " + UIHelper.RESET);
        String username = sc.nextLine().trim();
        
        System.out.print(UIHelper.YELLOW + "Password: " + UIHelper.RESET);
        String password = sc.nextLine().trim();
        
        // Validate credentials
        if (!USER_CREDENTIALS.containsKey(username)) {
            UIHelper.showError("Username not found!");
            System.out.print("\n" + UIHelper.CYAN + "Press Enter to continue..." + UIHelper.RESET);
            sc.nextLine();
            return;
        }
        
        if (!USER_CREDENTIALS.get(username).equals(password)) {
            UIHelper.showError("Incorrect password!");
            System.out.print("\n" + UIHelper.CYAN + "Press Enter to continue..." + UIHelper.RESET);
            sc.nextLine();
            return;
        }
        
        currentUsername = username;
        UIHelper.showSuccess("Login successful! Welcome " + username + "!");
        
        // User menu loop
        while (true) {
            UIHelper.showUserMenu(wallet.getBalance());
            int choice = getIntInput();
            
            if (choice == 0) {
                UIHelper.showInfo("Logged out. Goodbye " + currentUsername + "!");
                currentUsername = null;
                break;
            }
            
            switch (choice) 
            {
                 case 1:
                    browseAllEvents();
                    break;
                case 2:
                    filterMenu();
                    break;
                case 3:
                    bookTickets();
                    break;
                case 4:
                    viewMyBookings();
                    break;
                case 5:
                    rechargeWallet();
                    break;
                default:
                    UIHelper.showError("Invalid option!");
            }
        }
    }

    // Browse all events
    private static void browseAllEvents() {
        UIHelper.showSectionHeader("BROWSE EVENTS");
        List<Event> events = eventService.getAvailableEvents();
        UIHelper.displayEventsTable(events);
        
        System.out.print("\n" + UIHelper.CYAN + "Press Enter to continue..." + UIHelper.RESET);
        sc.nextLine();
    }

    // Filter menu
    private static void filterMenu() {
        while (true) {
            UIHelper.showFilterMenu();
            int choice = getIntInput();
            
            if (choice == 0) break;
            
            List<Event> filteredEvents = new ArrayList<>();
            
            switch (choice) {
                case 1:
                    filteredEvents = filterByCategory();
                    break;
                case 2:
                    filteredEvents = filterByDateRange();
                    break;
                case 3:
                    filteredEvents = filterByPriceRange();
                    break;
                case 4:
                    filteredEvents = searchByName();
                    break;
                case 5:
                    UIHelper.showSectionHeader("EARLY BIRD DEALS");
                    filteredEvents = eventService.filterEarlyBirdDeals();
                    break;
                case 6:
                    UIHelper.showSectionHeader("ALL EVENTS");
                    filteredEvents = eventService.getAvailableEvents();
                    break;
                default:
                    UIHelper.showError("Invalid choice!");
                    continue;
            }
            
            UIHelper.displayEventsTable(filteredEvents);
            System.out.print("\n" + UIHelper.CYAN + "Press Enter to continue..." + UIHelper.RESET);
            sc.nextLine();
        }
    }

    private static List<Event> filterByCategory() {
        UIHelper.showSectionHeader("FILTER BY CATEGORY");
        
        List<String> categories = eventService.getAllCategories();
        
        if (categories.isEmpty()) {
            UIHelper.showWarning("No categories available!");
            return new ArrayList<>();
        }
        
        System.out.println(UIHelper.YELLOW + "\nAvailable Categories:" + UIHelper.RESET);
        for (int i = 0; i < categories.size(); i++) {
            System.out.println(UIHelper.WHITE + "  [" + (i + 1) + "] " + categories.get(i) + UIHelper.RESET);
        }
        
        System.out.print(UIHelper.YELLOW + "\nSelect category number: " + UIHelper.RESET);
        int catChoice = getIntInput();
        
        if (catChoice < 1 || catChoice > categories.size()) {
            UIHelper.showError("Invalid category!");
            return new ArrayList<>();
        }
        
        String selectedCategory = categories.get(catChoice - 1);
        UIHelper.showInfo("Filtering by: " + selectedCategory);
        return eventService.filterByCategory(selectedCategory);
    }

    private static List<Event> filterByDateRange() {
        UIHelper.showSectionHeader("FILTER BY DATE RANGE");
        
        try {
            System.out.print(UIHelper.YELLOW + "Enter start date (YYYY-MM-DD): " + UIHelper.RESET);
            LocalDate startDate = LocalDate.parse(sc.nextLine());
            
            System.out.print(UIHelper.YELLOW + "Enter end date (YYYY-MM-DD): " + UIHelper.RESET);
            LocalDate endDate = LocalDate.parse(sc.nextLine());
            
            if (startDate.isAfter(endDate)) {
                UIHelper.showError("Start date must be before end date!");
                return new ArrayList<>();
            }
            
            return eventService.filterByDateRange(startDate, endDate);
        } catch (DateTimeParseException e) {
            UIHelper.showError("Invalid date format! Use YYYY-MM-DD");
            return new ArrayList<>();
        }
    }

    private static List<Event> filterByPriceRange() {
        UIHelper.showSectionHeader("FILTER BY PRICE RANGE");
        
        try {
            System.out.print(UIHelper.YELLOW + "Enter minimum price: Rs." + UIHelper.RESET);
            double minPrice = Double.parseDouble(sc.nextLine());
            
            System.out.print(UIHelper.YELLOW + "Enter maximum price: Rs." + UIHelper.RESET);
            double maxPrice = Double.parseDouble(sc.nextLine());
            
            if (minPrice < 0 || maxPrice < minPrice) {
                UIHelper.showError("Invalid price range!");
                return new ArrayList<>();
            }
            
            return eventService.filterByPriceRange(minPrice, maxPrice);
        } catch (NumberFormatException e) {
            UIHelper.showError("Invalid price format!");
            return new ArrayList<>();
        }
    }

    private static List<Event> searchByName() {
        UIHelper.showSectionHeader("SEARCH BY NAME");
        
        System.out.print(UIHelper.YELLOW + "Enter search keyword: " + UIHelper.RESET);
        String keyword = sc.nextLine().trim();
        
        if (keyword.isEmpty()) {
            UIHelper.showError("Search keyword cannot be empty!");
            return new ArrayList<>();
        }
        
        return eventService.searchByName(keyword);
    }

    // Book tickets with cart system
    private static void bookTickets() {
        UIHelper.showSectionHeader("BOOK TICKETS");
        
        List<Event> events = eventService.getAvailableEvents();
        UIHelper.displayEventsTable(events);
        
        System.out.print("\n" + UIHelper.YELLOW + "Enter event ID to book: " + UIHelper.RESET);
        String eventId = sc.nextLine().trim();
        
        Optional<Event> selectedEventOpt = eventService.findById(eventId);
        
        if (selectedEventOpt.isEmpty()) {
            UIHelper.showError("Event not found!");
            return;
        }
        
        Event selectedEvent = selectedEventOpt.get();
        
        if (selectedEvent.getAvailableSeats() <= 0) {
            UIHelper.showError("Sorry, this event is sold out!");
            return;
        }
        
        // Display event details and seat map
        UIHelper.displayEventDetails(selectedEvent);
        UIHelper.displaySeatMap(selectedEvent);
        
        // Shopping cart
        List<Booking.BookedSeat> cart = new ArrayList<>();
        double cartTotal = 0;
        
        while (true) {
            System.out.println("\n" + UIHelper.CYAN + "========== TICKET SELECTION ==========" + UIHelper.RESET);
            System.out.println(UIHelper.WHITE + "[1] Add tickets by quantity" + UIHelper.RESET);
            System.out.println(UIHelper.WHITE + "[2] Select specific seats" + UIHelper.RESET);
            System.out.println(UIHelper.WHITE + "[3] View cart" + UIHelper.RESET);
            System.out.println(UIHelper.WHITE + "[4] Proceed to checkout" + UIHelper.RESET);
            System.out.println(UIHelper.WHITE + "[5] Clear cart" + UIHelper.RESET);
            System.out.println(UIHelper.WHITE + "[0] Cancel booking" + UIHelper.RESET);
            System.out.print(UIHelper.YELLOW + "Enter choice: " + UIHelper.RESET);
            
            int choice = getIntInput();
            
            if (choice == 0) {
                UIHelper.showWarning("Booking cancelled.");
                return;
            }
            
            switch (choice) {
                case 1:
                    addTicketsByQuantity(selectedEvent, cart);
                    break;
                case 2:
                    selectSpecificSeats(selectedEvent, cart);
                    break;
                case 3:
                    cartTotal = calculateCartTotal(cart);
                    UIHelper.displayCart(cart, cartTotal);
                    break;
                case 4:
                    if (cart.isEmpty()) {
                        UIHelper.showError("Cart is empty! Add tickets first.");
                    } else {
                        cartTotal = calculateCartTotal(cart);
                        proceedToCheckout(selectedEvent, cart, cartTotal);
                        return;
                    }
                    break;
                case 5:
                    cart.clear();
                    UIHelper.showSuccess("Cart cleared!");
                    break;
                default:
                    UIHelper.showError("Invalid choice!");
            }
        }
    }

    // Add tickets by quantity (auto-select best available seats)
    private static void addTicketsByQuantity(Event event, List<Booking.BookedSeat> cart) {
        System.out.println("\n" + UIHelper.YELLOW + "Add Tickets by Quantity:" + UIHelper.RESET);
        
        System.out.print(UIHelper.WHITE + "Regular tickets (available: " + event.getAvailableSeatsCountByType("Regular") + "): " + UIHelper.RESET);
        int regularQty = getIntInput();
        
        System.out.print(UIHelper.WHITE + "Premium tickets (available: " + event.getAvailableSeatsCountByType("Premium") + "): " + UIHelper.RESET);
        int premiumQty = getIntInput();
        
        System.out.print(UIHelper.WHITE + "VIP tickets (available: " + event.getAvailableSeatsCountByType("VIP") + "): " + UIHelper.RESET);
        int vipQty = getIntInput();
        
        // Validate quantities
        if (regularQty < 0 || premiumQty < 0 || vipQty < 0) {
            UIHelper.showError("Invalid quantities!");
            return;
        }
        
        if (regularQty > event.getAvailableSeatsCountByType("Regular") ||
            premiumQty > event.getAvailableSeatsCountByType("Premium") ||
            vipQty > event.getAvailableSeatsCountByType("VIP")) {
            UIHelper.showError("Not enough seats available!");
            return;
        }
        
        // Add Regular seats
        List<Event.Seat> regularSeats = event.getAvailableSeatsByType("Regular");
        for (int i = 0; i < regularQty && i < regularSeats.size(); i++) {
            Event.Seat seat = regularSeats.get(i);
            double price = event.calculatePrice("Regular");
            cart.add(new Booking.BookedSeat(seat.getSeatId(), "Regular", price));
        }
        
        // Add Premium seats
        List<Event.Seat> premiumSeats = event.getAvailableSeatsByType("Premium");
        for (int i = 0; i < premiumQty && i < premiumSeats.size(); i++) {
            Event.Seat seat = premiumSeats.get(i);
            double price = event.calculatePrice("Premium");
            cart.add(new Booking.BookedSeat(seat.getSeatId(), "Premium", price));
        }
        
        // Add VIP seats
        List<Event.Seat> vipSeats = event.getAvailableSeatsByType("VIP");
        for (int i = 0; i < vipQty && i < vipSeats.size(); i++) {
            Event.Seat seat = vipSeats.get(i);
            double price = event.calculatePrice("VIP");
            cart.add(new Booking.BookedSeat(seat.getSeatId(), "VIP", price));
        }
        
        UIHelper.showSuccess("Added " + (regularQty + premiumQty + vipQty) + " tickets to cart!");
    }

    // Select specific seats manually
    private static void selectSpecificSeats(Event event, List<Booking.BookedSeat> cart) {
        UIHelper.displaySeatMap(event);
        
        System.out.print("\n" + UIHelper.YELLOW + "Enter seat ID (e.g., A5, B3): " + UIHelper.RESET);
        String seatId = sc.nextLine().trim().toUpperCase();
        
        Event.Seat seat = event.getSeatMap().get(seatId);
        
        if (seat == null) {
            UIHelper.showError("Invalid seat ID!");
            return;
        }
        
        if (seat.isBooked()) {
            UIHelper.showError("Seat already booked!");
            return;
        }
        
        // Check if already in cart
        for (Booking.BookedSeat bookedSeat : cart) {
            if (bookedSeat.getSeatId().equals(seatId)) {
                UIHelper.showError("Seat already in your cart!");
                return;
            }
        }
        
        double price = event.calculatePrice(seat.getSeatType());
        cart.add(new Booking.BookedSeat(seatId, seat.getSeatType(), price));
        UIHelper.showSuccess("Seat " + seatId + " added to cart!");
    }

    // Calculate cart total
    private static double calculateCartTotal(List<Booking.BookedSeat> cart) {
        return cart.stream().mapToDouble(Booking.BookedSeat::getPrice).sum();
    }

    // Proceed to checkout
    private static void proceedToCheckout(Event event, List<Booking.BookedSeat> cart, double total) {
        double walletBefore = wallet.getBalance();
        
        // Display cart summary
        UIHelper.displayCart(cart, total);
        
        System.out.println("\n" + UIHelper.WHITE + "Your Wallet Balance: Rs." + String.format("%.2f", walletBefore) + UIHelper.RESET);
        
        if (!wallet.hasSufficientBalance(total)) {
            UIHelper.showError("Insufficient wallet balance!");
            System.out.println(UIHelper.RED + "Required: Rs." + String.format("%.2f", total) + UIHelper.RESET);
            System.out.println(UIHelper.RED + "Current Balance: Rs." + String.format("%.2f", walletBefore) + UIHelper.RESET);
            System.out.println(UIHelper.RED + "Shortfall: Rs." + String.format("%.2f", total - walletBefore) + UIHelper.RESET);
            return;
        }
        
        UIHelper.showConfirmationPrompt("Confirm booking?");
        String confirm = sc.nextLine().trim();
        
        if (!confirm.equalsIgnoreCase("yes")) {
            UIHelper.showWarning("Booking cancelled.");
            return;
        }
        
        try {
            UIHelper.showLoading("Processing your booking");
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        
        // Book the seats
        List<String> seatIds = new ArrayList<>();
        for (Booking.BookedSeat seat : cart) {
            seatIds.add(seat.getSeatId());
        }
        
        if (!event.bookSeats(seatIds)) {
            UIHelper.showError("Booking failed! Some seats may have been taken.");
            return;
        }
        
        // Deduct payment
        wallet.deduct(total);
        
        // Create booking
        Booking booking = bookingService.bookMultipleSeats(event, cart, total);
        
        if (booking != null) {
            double walletAfter = wallet.getBalance();
            UIHelper.showSuccess("Booking Confirmed!");
            UIHelper.displayBookingSummary(event, cart, total, walletBefore, walletAfter);
            System.out.println("\n" + UIHelper.GREEN + "Booking ID: " + booking.getBookingId() + UIHelper.RESET);
        } else {
            UIHelper.showError("Booking failed! Please try again.");
        }
        
        System.out.print("\n" + UIHelper.CYAN + "Press Enter to continue..." + UIHelper.RESET);
        sc.nextLine();
    }

    // View my bookings
    private static void viewMyBookings() {
        UIHelper.showSectionHeader("MY BOOKINGS");
        List<Booking> bookings = bookingService.getBookingsSortedByDate();
        UIHelper.displayBookingsTable(bookings);
        
        System.out.print("\n" + UIHelper.CYAN + "Press Enter to continue..." + UIHelper.RESET);
        sc.nextLine();
    }

    // Recharge wallet
    private static void rechargeWallet() {
        UIHelper.showSectionHeader("RECHARGE WALLET");
        
        System.out.println(UIHelper.WHITE + "Current Balance: Rs." + String.format("%.2f", wallet.getBalance()) + UIHelper.RESET);
        System.out.print(UIHelper.YELLOW + "\nEnter amount to recharge: Rs." + UIHelper.RESET);
        
        try {
            double amount = Double.parseDouble(sc.nextLine());
            
            if (amount <= 0) {
                UIHelper.showError("Amount must be positive!");
                return;
            }
            
            if (amount > 10000) {
                UIHelper.showError("Maximum recharge amount is Rs.10,000!");
                return;
            }
            
            wallet.addFunds(amount);
            UIHelper.showSuccess("Wallet recharged successfully!");
            System.out.println(UIHelper.GREEN + "New Balance: Rs." + String.format("%.2f", wallet.getBalance()) + UIHelper.RESET);
            
        } catch (NumberFormatException e) {
            UIHelper.showError("Invalid amount format!");
        }
        
        System.out.print("\n" + UIHelper.CYAN + "Press Enter to continue..." + UIHelper.RESET);
        sc.nextLine();
    }

    // ==================== ADMIN PANEL ====================
    private static void adminPanel() {
        // Password check
        UIHelper.showSectionHeader("ADMIN LOGIN");
        System.out.print(UIHelper.YELLOW + "Enter Admin Password: " + UIHelper.RESET);
        String inputPassword = sc.nextLine().trim();
        
        if (!inputPassword.equals(ADMIN_PASSWORD)) {
            UIHelper.showError("Incorrect password! Access denied.");
            System.out.print("\n" + UIHelper.CYAN + "Press Enter to continue..." + UIHelper.RESET);
            sc.nextLine();
            return;
        }
        
        UIHelper.showSuccess("Login successful! Welcome Admin.");
        
        // Admin menu loop
        while (true) {
            UIHelper.showAdminMenu();
            int choice = getIntInput();
            
            if (choice == 0) {
                UIHelper.showInfo("Logged out from Admin Panel");
                break;
            }
            
            switch (choice) {
                case 1:
                    addNewEvent();
                    break;
                case 2:
                    viewAllEvents();
                    break;
                case 3:
                    deleteEvent();
                    break;
                case 4:
                    viewAllBookings();
                    break;
                default:
                    UIHelper.showError("Invalid option!");
            }
        }
    }

    // Add new event
    private static void addNewEvent() {
        UIHelper.showSectionHeader("ADD NEW EVENT");
        
        try {
            System.out.print(UIHelper.YELLOW + "Event Name: " + UIHelper.RESET);
            String name = sc.nextLine().trim();
            
            if (name.isEmpty()) {
                UIHelper.showError("Event name cannot be empty!");
                return;
            }
            
            System.out.print(UIHelper.YELLOW + "Category (Concert/Sports/Theater/Conference): " + UIHelper.RESET);
            String category = sc.nextLine().trim();
            
            System.out.print(UIHelper.YELLOW + "Event Date (YYYY-MM-DD): " + UIHelper.RESET);
            LocalDate date = LocalDate.parse(sc.nextLine());
            
            if (date.isBefore(LocalDate.now())) {
                UIHelper.showError("Event date cannot be in the past!");
                return;
            }
            
            System.out.print(UIHelper.YELLOW + "Total Seats: " + UIHelper.RESET);
            int totalSeats = Integer.parseInt(sc.nextLine());
            
            if (totalSeats <= 0) {
                UIHelper.showError("Total seats must be positive!");
                return;
            }
            
            System.out.print(UIHelper.YELLOW + "Regular Price (Rs.): " + UIHelper.RESET);
            double regularPrice = Double.parseDouble(sc.nextLine());
            
            System.out.print(UIHelper.YELLOW + "Premium Price (Rs.): " + UIHelper.RESET);
            double premiumPrice = Double.parseDouble(sc.nextLine());
            
            System.out.print(UIHelper.YELLOW + "VIP Price (Rs.): " + UIHelper.RESET);
            double vipPrice = Double.parseDouble(sc.nextLine());
            
            if (regularPrice <= 0 || premiumPrice <= 0 || vipPrice <= 0) {
                UIHelper.showError("Prices must be positive!");
                return;
            }
            
            System.out.print(UIHelper.YELLOW + "Early Bird Days: " + UIHelper.RESET);
            int earlyBirdDays = Integer.parseInt(sc.nextLine());
            
            System.out.print(UIHelper.YELLOW + "Early Bird Discount (0-1, e.g., 0.2 for 20%): " + UIHelper.RESET);
            double earlyBirdDiscount = Double.parseDouble(sc.nextLine());
            
            if (earlyBirdDiscount < 0 || earlyBirdDiscount > 1) {
                UIHelper.showError("Discount must be between 0 and 1!");
                return;
            }
            
            // Create event
            String id = "E" + (eventService.listEvents().size() + 1);
            Event newEvent = new Event(id, name, category, totalSeats, 
                                      regularPrice, premiumPrice, vipPrice,
                                      date, earlyBirdDays, earlyBirdDiscount);
            eventService.addEvent(newEvent);
            
            UIHelper.showSuccess("Event added successfully!");
            System.out.println(UIHelper.GREEN + "Event ID: " + newEvent.getId() + UIHelper.RESET);
            
        } catch (DateTimeParseException e) {
            UIHelper.showError("Invalid date format! Use YYYY-MM-DD");
        } catch (NumberFormatException e) {
            UIHelper.showError("Invalid number format!");
        }
        
        System.out.print("\n" + UIHelper.CYAN + "Press Enter to continue..." + UIHelper.RESET);
        sc.nextLine();
    }

    // View all events (admin view)
    private static void viewAllEvents() {
        UIHelper.showSectionHeader("ALL EVENTS");
        List<Event> events = eventService.listEvents();
        UIHelper.displayEventsTable(events);
        
        System.out.print("\n" + UIHelper.CYAN + "Press Enter to continue..." + UIHelper.RESET);
        sc.nextLine();
    }

    // Delete event
    private static void deleteEvent() {
        UIHelper.showSectionHeader("DELETE EVENT");
        
        List<Event> events = eventService.listEvents();
        UIHelper.displayEventsTable(events);
        
        System.out.print("\n" + UIHelper.YELLOW + "Enter Event ID to delete: " + UIHelper.RESET);
        String eventId = sc.nextLine().trim();
        
        Optional<Event> eventOpt = eventService.findById(eventId);
        
        if (eventOpt.isEmpty()) {
            UIHelper.showError("Event not found!");
            return;
        }
        
        Event event = eventOpt.get();
        
        System.out.println("\n" + UIHelper.RED + "⚠ WARNING: This will delete the event: " + event.getName() + UIHelper.RESET);
        UIHelper.showConfirmationPrompt("Are you sure you want to delete this event?");
        String confirm = sc.nextLine().trim();
        
        if (confirm.equalsIgnoreCase("yes")) {
            if (eventService.removeEvent(eventId)) {
                UIHelper.showSuccess("Event deleted successfully!");
            } else {
                UIHelper.showError("Failed to delete event!");
            }
        } else {
            UIHelper.showWarning("Deletion cancelled.");
        }
        
        System.out.print("\n" + UIHelper.CYAN + "Press Enter to continue..." + UIHelper.RESET);
        sc.nextLine();
    }

    // View all bookings
    private static void viewAllBookings() {
        UIHelper.showSectionHeader("ALL BOOKINGS");
        List<Booking> bookings = bookingService.getAllBookings();
        UIHelper.displayBookingsTable(bookings);
        
        System.out.print("\n" + UIHelper.CYAN + "Press Enter to continue..." + UIHelper.RESET);
        sc.nextLine();
    }

    // ==================== UTILITY METHODS ====================
    
    // Preload sample events
    private static void preloadEvents() {
        LocalDate today = LocalDate.now();
        
        Event event1 = new Event(
            "E1",
            "Rock Concert 2025",
            "Concert",
            100,
            1000.0,
            1500.0,
            2000.0,
            today.plusDays(30),
            10,
            0.2
        );
        
        Event event2 = new Event(
            "E2",
            "Tech Conference 2025",
            "Conference",
            150,
            2000.0,
            2500.0,
            3000.0,
            today.plusDays(45),
            20,
            0.15
        );
        
        Event event3 = new Event(
            "E3",
            "Football Championship",
            "Sports",
            200,
            800.0,
            1000.0,
            1500.0,
            today.plusDays(60),
            30,
            0.25
        );
        
        Event event4 = new Event(
            "E4",
            "Shakespeare's Hamlet",
            "Theater",
            80,
            600.0,
            800.0,
            1200.0,
            today.plusDays(15),
            5,
            0.1
        );
        
        Event event5 = new Event(
            "E5",
            "Jazz Night",
            "Concert",
            60,
            900.0,
            1200.0,
            1800.0,
            today.plusDays(20),
            7,
            0.3
        );
        
        eventService.addEvent(event1);
        eventService.addEvent(event2);
        eventService.addEvent(event3);
        eventService.addEvent(event4);
        eventService.addEvent(event5);
    }

    // Safe integer input
    private static int getIntInput() {
        while (true) {
            try {
                String input = sc.nextLine().trim();
                return Integer.parseInt(input);
            } catch (NumberFormatException e) {
                UIHelper.showError("Please enter a valid number!");
                System.out.print(UIHelper.YELLOW + "Try again: " + UIHelper.RESET);
            }
        }
    }
}