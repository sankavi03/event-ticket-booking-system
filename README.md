# Event Booking System

A comprehensive console-based event booking application developed in Java that allows users to browse events, book tickets with seat selection, and manage bookings with an integrated wallet system.

## Features

### User Portal

- **Secure Login System** - Username and password authentication
- **Event Browsing** - View all available events with detailed information
- **Advanced Filtering** - 
    Filter events by:
    - Category (Concert, Sports, Theater, Conference)
    - Date range
    - Price range
    - Search by name
    - Early bird deals
- **Smart Seat Selection** - Interactive seat map with:
  - Visual seat availability (Regular, Premium, VIP)
  - Select specific seats or choose by quantity
  - Real-time seat booking status
- **Shopping Cart** - Add multiple tickets before checkout
- **Integrated Wallet System** - Secure payment with wallet balance
- **Booking History** - View all past bookings with details

### Admin Panel
- **Password Protected** - Secure admin access
- **Event Management** - Add, view, and delete events
- **Booking Overview** - Monitor all customer bookings
- **Real-time Updates** - Track seat availability and revenue

### Additional Features
- **Early Bird Discounts** - Automatic discount calculation based on booking date
- **Dynamic Pricing** - Three tier pricing (Regular, Premium, VIP)
- **Color-coded UI** - Enhanced terminal interface with ANSI colors
- **Input Validation** - Comprehensive error handling

## Prerequisites 

- Java Development Kit (JDK) 8 or higher
- Any Java IDE (Eclipse, IntelliJ IDEA, VS Code) or terminal/command prompt

## Installation & Setup

1. **Download the project** containing the following structure:
```
TICKET_MANAGEMENT_SYSTEM/
|__ src/
|   ├── main/
|   │   └── java/
|   |         |___main/
|   |         |       |___EventBookingSystem.java
|   |         |       |___TestDriver.java
|   |         |____models/
|   |         |      |___Event.java
|   |         |      |___Booking.java
|   |         |      |___Wallet.java
|   |         |      |___User.java
|   |         |      |___ConcertEvent.java
|   |         |      |___MovieEvent.java
|   |         |      |___GenericEvent.java
|   |         |____services/
|   |         |      |___EventService.java
|   |         |      |___BookingService.java
|   |         |      |___AdminService.java
|   |         |      |___UserService.java
|   |         |      |___PricingService.java
|   |         |____utils/
|   |         |      |___UIHelper.java
|   |         |      |___Persistence.java
|   |         |____test/
|   |                |___EventTest.java
|   
|    
|__ events.csv
|__ pom.xml
|__README.md 

2. **Compile the project**:
```bash
javac main/EventBookingSystem.java
```

3. **Run the application**:
```bash
java main.EventBookingSystem
```

## Login Credentials

### User Accounts
| Username | Password |
|----------|----------|
| user1    | 1234     |
| user2    | 5678     |
| user3    | abcd     |

### Admin Account
- **Password:** `admin123`

## How to Use

### For Users

1. **Login**
   - Select option [1] from main menu
   - Enter username and password
   - Initial wallet balance: Rs.5000

2. **Browse Events**
   - View all available events with dates, prices, and seat availability
   - Early bird deals are highlighted in green

3. **Book Tickets**
   - Select an event by ID
   - View interactive seat map
   - Choose booking method:
     - **By Quantity:** Specify number of Regular/Premium/VIP tickets
     - **Specific Seats:** Select exact seat IDs (e.g., A5, B3)
   - Add to cart and review before checkout
   - Confirm payment from wallet

4. **Manage Wallet**
   - Recharge wallet (Max: Rs.10,000 per transaction)
   - View current balance

5. **View Bookings**
   - Check booking history with booking IDs
   - See all booked seats and total spending

### For Admins

1. **Login**
   - Select option [2] from main menu
   - Enter admin password: `admin123`

2. **Add Events**
   - Provide event details:
     - Name, category, date
     - Total seats
     - Pricing (Regular, Premium, VIP)
     - Early bird discount settings

3. **Manage Events**
   - View all events
   - Delete events (with confirmation)

4. **Monitor Bookings**
   - View all user bookings system-wide

##  Project Structure

### Main Components

**EventBookingSystem.java** - Main application class with UI flow control

**Models Package:**
- `Event.java` - Event entity with seat management
- `Booking.java` - Booking records with multi-seat support
- `Wallet.java` - User wallet for payments

**Services Package:**
- `EventService.java` - Event CRUD operations and filtering
- `BookingService.java` - Booking management and revenue tracking

**Utils Package:**
- `UIHelper.java` - Console UI formatting with ANSI colors

##  Key Functionalities

### Seat Management
- Automatic seat layout generation (50% Regular, 30% Premium, 20% VIP)
- Real-time seat availability tracking
- Seat booking validation
- Visual seat map display

### Pricing System
- Base prices for three seat categories
- Early bird discount calculation
- Automatic price computation at checkout

### Wallet System
- Balance tracking
- Recharge functionality
- Payment validation
- Transaction history

##  Sample Events (Pre-loaded)

1. **Rock Concert 2025** - 100 seats, Concert category
2. **Tech Conference 2025** - 150 seats, Conference category
3. **Football Championship** - 200 seats, Sports category
4. **Shakespeare's Hamlet** - 80 seats, Theater category
5. **Jazz Night** - 60 seats, Concert category

##  UI Features

- Color-coded output for better readability
- Box-drawing characters for professional tables
- Status indicators (Available/Booked seats)
- Error and success message formatting
- Loading animations during processing

##  Important Notes

- Wallet balance starts at Rs.5000 for all users
- Maximum recharge limit: Rs.10,000 per transaction
- Event dates must be in the future
- Seat bookings are permanent and cannot be cancelled
- Admin password change requires code modification

##  Error Handling

- Invalid input validation
- Insufficient balance checks
- Seat availability verification
- Date format validation
- Duplicate seat booking prevention

##  Future Enhancements

- User registration system
- Booking cancellation feature
- Payment gateway integration
- Email confirmation system
- Database persistence
- Multi-user wallet separation
- Event search by location
- Booking modification

##  Authors 

[SHRUTHI, SIDDARTH ,SANKAVI]
[CSE C]

## License

This project is submitted as part of academic coursework.

---