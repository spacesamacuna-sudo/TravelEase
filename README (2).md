# Travel Ease

**Tour Reservation and Booking Management** — a desktop application built with Java Swing for creating, tracking, and managing customer tour bookings.

Travel Ease gives a small travel agency a simple way to register reservations, see live pricing as a booking is filled in, and keep an eye on how many bookings are pending, confirmed, or cancelled.

---

## Features

### Dashboard
- Summary cards for **Total Bookings**, **Confirmed**, **Pending**, and **Booking Value** (cancelled bookings are excluded from the value).
- Average party size across active bookings.
- Tour package list with duration, price per guest, and a live booking count per package, plus a one-click **Book** button.
- The five most recent reservations with colour-coded status pills.
- Time-based greeting and a live clock in the header.

### New Reservation
- Form for customer name, contact number, tour package, booking type, travel date, number of guests, and initial status.
- **Live price summary** that updates as you type, showing price per guest, subtotal, the booking-type adjustment, and the total.
- Clear, field-specific validation messages (the invalid field is focused automatically).

### Manage Bookings
- Searchable, sortable table of all bookings.
- Search by ID, customer, contact, destination, type, or status, and filter by status.
- **View Details** (or double-click a row), **Update Status**, and **Delete Booking** (with confirmation).
- Sidebar badge showing the total number of bookings.

### Extras
- Keyboard shortcuts: `Ctrl+1` Dashboard, `Ctrl+2` New Reservation, `Ctrl+3` Manage Bookings.
- Status bar with timed confirmation messages.
- Custom-drawn UI components (gradient panels, cards, pills, icon badges, styled buttons) instead of default Swing look.

---

## Tour Packages

| Package | Duration | Price per guest | Highlights |
|---|---|---|---|
| Baguio City Tour | 2 Days / 1 Night | ₱2,500.00 | Burnham Park, Mines View, Strawberry Farm |
| Boracay Beach Escape | 3 Days / 2 Nights | ₱6,500.00 | White Beach, island hopping, sunset sail |
| Palawan Island Adventure | 4 Days / 3 Nights | ₱8,000.00 | Underground River, El Nido, Coron lagoons |
| Cebu Heritage Tour | 2 Days / 1 Night | ₱3,500.00 | Basilica del Santo Niño, Magellan's Cross |
| Bohol Countryside Tour | 2 Days / 1 Night | ₱4,000.00 | Chocolate Hills, tarsiers, Loboc River |

## Booking Types and Pricing

| Type | Rule |
|---|---|
| **Standard** | Guests × price per guest |
| **Premium** | Standard total **+20%** (private guide and upgraded transport) |
| **Group** | Standard total **−10%**, for parties of **10 or more** guests |

## Validation Rules

- Customer name is required.
- Contact number must be 7–20 characters, using digits, spaces, `+`, `-`, `(` and `)` only.
- Travel date must use `YYYY-MM-DD` and cannot be in the past.
- Guests must be a whole number from 1 to 50.
- Group bookings require at least 10 guests.
- Status must be `Pending`, `Confirmed`, or `Cancelled`.

---

## Getting Started

### Requirements
- Java Development Kit (JDK) 8 or newer

### Compile and run

Clone the repository, then from the project folder:

```bash
git clone https://github.com/spacesamacuna-sudo/TravelEase.git
cd TravelEase

javac -d out *.java
java -cp out travelease.TravelEase
```

The source files declare `package travelease;`, so the `-d out` flag places the compiled classes in the correct package folder and the app is launched with its fully qualified name.

> **Note:** Bookings are stored in memory only. Data is cleared when the application is closed.

---

## Project Structure

```
TravelEase/
├── TravelEase.java            # Main window: dashboard, reservation form, booking management
│
├── Booking.java               # Abstract base class: validation, status, shared logic
├── TourBooking.java           # Standard booking
├── PremiumBooking.java        # Premium booking (+20%)
├── GroupBooking.java          # Group booking (-10%, minimum 10 guests)
├── InvalidBookingException.java  # Checked exception carrying the offending field name
│
├── Theme.java                 # Colours, fonts, and shared UI helpers
├── AppButton.java / ButtonStyle.java   # Styled buttons
├── NavButton.java             # Sidebar navigation button with badge
├── CardPanel.java             # Rounded card container
├── GradientPanel.java         # Gradient backgrounds
├── TintPanel.java             # Translucent rounded panel
├── IconBadge.java / LogoMark.java / Dot.java / Pill.java   # Small custom-drawn widgets
├── HintField.java             # Text field with placeholder text
├── ScrollPage.java            # Scroll-friendly page container
├── DocChange.java             # Simplified DocumentListener
└── CellRenderer.java / HeaderRenderer.java / StatusRenderer.java   # JTable renderers
```

## Object-Oriented Design

- **Inheritance:** `PremiumBooking` and `GroupBooking` extend `TourBooking`, which extends the abstract `Booking`.
- **Polymorphism:** each booking type overrides `getTotalPrice()`, `getTypeName()`, `getTypeCode()`, and `getAdjustmentLabel()`, so the UI works with any `Booking` without knowing its type.
- **Encapsulation:** booking fields are private and final (except status), with validation enforced in the constructor and in `setStatus`.
- **Custom exception handling:** `InvalidBookingException` reports both the message and the field that failed, so the UI can focus the right input.

---

## Possible Improvements

- Save and load bookings (file or database) so data survives restarts.
- Edit an existing booking's details, not just its status.
- Export bookings to CSV or PDF.
- Add or edit tour packages from within the app.

---

## Author

Created by [spacesamacuna-sudo](https://github.com/spacesamacuna-sudo).
