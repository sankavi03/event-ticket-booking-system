import java.time.LocalDate;
import java.util.Arrays;
import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import models.Event;

class EventTest {
    
    private Event event;
    private LocalDate futureDate;
    
    @BeforeEach
    void setUp() {
        futureDate = LocalDate.now().plusDays(30);
        event = new Event("E1", "Test Concert", "Concert", 100,
                         1000.0, 1500.0, 2000.0, futureDate, 10, 0.2);
    }
    
    @Test
    @DisplayName("Test Event Creation")
    void testEventCreation() {
        assertNotNull(event);
        assertEquals("E1", event.getId());
        assertEquals("Test Concert", event.getName());
        assertEquals("Concert", event.getCategory());
        assertEquals(100, event.getTotalSeats());
        assertEquals(1000.0, event.getRegularPrice());
        assertEquals(1500.0, event.getPremiumPrice());
        assertEquals(2000.0, event.getVipPrice());
    }
    
    @Test
    @DisplayName("Test Initial Available Seats")
    void testInitialAvailableSeats() {
        assertEquals(100, event.getAvailableSeats());
        assertEquals(0, event.getBookedSeats());
    }
    
    @Test
    @DisplayName("Test Book Single Seat")
    void testBookSingleSeat() {
        assertTrue(event.bookSeat());
        assertEquals(99, event.getAvailableSeats());
        assertEquals(1, event.getBookedSeats());
    }
    
    @Test
    @DisplayName("Test Book Specific Seat")
    void testBookSpecificSeat() {
        assertTrue(event.bookSeat("A1"));
        assertFalse(event.bookSeat("A1")); // Already booked
        assertEquals(99, event.getAvailableSeats());
    }
    
    @Test
    @DisplayName("Test Book Multiple Seats")
    void testBookMultipleSeats() {
        List<String> seats = Arrays.asList("A1", "A2", "A3");
        assertTrue(event.bookSeats(seats));
        assertEquals(97, event.getAvailableSeats());
    }
    
    @Test
    @DisplayName("Test Book Duplicate Seats Fails")
    void testBookDuplicateSeatsFails() {
        event.bookSeat("A1");
        List<String> seats = Arrays.asList("A1", "A2");
        assertFalse(event.bookSeats(seats)); // Should fail because A1 is booked
    }
    
    @Test
    @DisplayName("Test Get Available Seats By Type")
    void testGetAvailableSeatsByType() {
        List<Event.Seat> regularSeats = event.getAvailableSeatsByType("Regular");
        assertFalse(regularSeats.isEmpty());
        
        List<Event.Seat> premiumSeats = event.getAvailableSeatsByType("Premium");
        assertFalse(premiumSeats.isEmpty());
        
        List<Event.Seat> vipSeats = event.getAvailableSeatsByType("VIP");
        assertFalse(vipSeats.isEmpty());
    }
    
    @Test
    @DisplayName("Test Calculate Price With Early Bird")
    void testCalculatePriceWithEarlyBird() {
        Event earlyBirdEvent = new Event("E2", "Early Concert", "Concert", 100,
                                        1000.0, 1500.0, 2000.0,
                                        LocalDate.now().plusDays(30), 15, 0.2);
        
        double regularPrice = earlyBirdEvent.calculatePrice("Regular");
        assertEquals(800.0, regularPrice, 0.01); // 20% discount
    }
    
    @Test
    @DisplayName("Test Calculate Price Without Early Bird")
    void testCalculatePriceWithoutEarlyBird() {
        Event noDiscountEvent = new Event("E3", "Late Concert", "Concert", 100,
                                         1000.0, 1500.0, 2000.0,
                                         LocalDate.now().plusDays(5), 10, 0.2);
        
        double regularPrice = noDiscountEvent.calculatePrice("Regular");
        assertEquals(1000.0, regularPrice, 0.01); // No discount
    }
    
    @Test
    @DisplayName("Test Early Bird Eligibility")
    void testEarlyBirdEligibility() {
        Event eligibleEvent = new Event("E4", "Future Event", "Concert", 100,
                                       1000.0, 1500.0, 2000.0,
                                       LocalDate.now().plusDays(30), 15, 0.2);
        assertTrue(eligibleEvent.isEarlyBirdEligible());
        
        Event notEligibleEvent = new Event("E5", "Soon Event", "Concert", 100,
                                          1000.0, 1500.0, 2000.0,
                                          LocalDate.now().plusDays(5), 10, 0.2);
        assertFalse(notEligibleEvent.isEarlyBirdEligible());
    }
    
    @Test
    @DisplayName("Test Get Minimum Price")
    void testGetMinimumPrice() {
        double minPrice = event.getMinimumPrice();
        assertTrue(minPrice > 0);
        assertTrue(minPrice <= event.getRegularPrice());
    }
    
    @Test
    @DisplayName("Test Seat Map Generation")
    void testSeatMapGeneration() {
        Map<String, Event.Seat> seatMap = event.getSeatMap();
        assertNotNull(seatMap);
        assertFalse(seatMap.isEmpty());
        assertEquals(100, seatMap.size());
    }
    
    @Test
    @DisplayName("Test Available Seats Count By Type")
    void testAvailableSeatsCountByType() {
        int regularCount = event.getAvailableSeatsCountByType("Regular");
        int premiumCount = event.getAvailableSeatsCountByType("Premium");
        int vipCount = event.getAvailableSeatsCountByType("VIP");
        
        assertTrue(regularCount > 0);
        assertTrue(premiumCount > 0);
        assertTrue(vipCount > 0);
        assertEquals(100, regularCount + premiumCount + vipCount);
    }
    
    @Test
    @DisplayName("Test Base Price Methods")
    void testBasePriceMethods() {
        assertEquals(1000.0, event.getBasePrice("Regular"));
        assertEquals(1500.0, event.getBasePrice("Premium"));
        assertEquals(2000.0, event.getBasePrice("VIP"));
    }
    
    @Test
    @DisplayName("Test Discount Amount Calculation")
    void testDiscountAmount() {
        Event discountEvent = new Event("E6", "Discount Event", "Concert", 100,
                                       1000.0, 1500.0, 2000.0,
                                       LocalDate.now().plusDays(30), 15, 0.2);
        
        double discount = discountEvent.getDiscountAmount("Regular");
        assertEquals(200.0, discount, 0.01); // 20% of 1000
    }
    
    @Test
    @DisplayName("Test Formatted Date")
    void testFormattedDate() {
        String formattedDate = event.getFormattedDate();
        assertNotNull(formattedDate);
        assertFalse(formattedDate.isEmpty());
    }
    
    @Test
    @DisplayName("Test Formatted Date Short")
    void testFormattedDateShort() {
        String shortDate = event.getFormattedDateShort();
        assertNotNull(shortDate);
        assertTrue(shortDate.matches("\\d{4}-\\d{2}-\\d{2}"));
    }
    
    @Test
    @DisplayName("Test Seat Inner Class")
    void testSeatInnerClass() {
        Event.Seat seat = new Event.Seat("A1", "Regular", false);
        assertEquals("A1", seat.getSeatId());
        assertEquals("Regular", seat.getSeatType());
        assertFalse(seat.isBooked());
        
        seat.setBooked(true);
        assertTrue(seat.isBooked());
    }
    
    @Test
    @DisplayName("Test Book All Seats")
    void testBookAllSeats() {
        for (int i = 0; i < 100; i++) {
            assertTrue(event.bookSeat());
        }
        assertEquals(0, event.getAvailableSeats());
        assertFalse(event.bookSeat()); // Should fail, no seats left
    }
}