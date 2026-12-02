package travelease;

import java.time.LocalDate;

public abstract class Booking {
    public static final int MAX_GUESTS = 50;
    public static final String[] STATUSES = {"Pending", "Confirmed", "Cancelled"};

    private final int id;
    private final String customer;
    private final String contact;
    private final String destination;
    private final LocalDate travelDate;
    private final int guests;
    private final double pricePerGuest;
    private String status;

    public Booking(int id, String customer, String contact, String destination,
                   LocalDate travelDate, int guests, double pricePerGuest, String status)
            throws InvalidBookingException {
        if (customer == null || customer.trim().isEmpty()) {
            throw new InvalidBookingException("Please enter the customer's name.", "customer");
        }
        if (contact == null || !contact.matches("[0-9+()\\- ]{7,20}")) {
            throw new InvalidBookingException(
                    "Please enter a valid contact number (digits, spaces, + and - only).", "contact");
        }
        if (travelDate == null || travelDate.isBefore(LocalDate.now())) {
            throw new InvalidBookingException("The travel date cannot be in the past.", "date");
        }
        if (guests < 1 || guests > MAX_GUESTS) {
            throw new InvalidBookingException(
                    "The number of guests must be between 1 and " + MAX_GUESTS + ".", "guests");
        }
        if (!isValidStatus(status)) {
            throw new InvalidBookingException("Invalid booking status: " + status, "status");
        }

        this.id = id;
        this.customer = customer.trim();
        this.contact = contact.trim();
        this.destination = destination;
        this.travelDate = travelDate;
        this.guests = guests;
        this.pricePerGuest = pricePerGuest;
        this.status = status;
    }

    public abstract double getTotalPrice();
    public abstract String getTypeName();
    public abstract char getTypeCode();
    public abstract String getAdjustmentLabel();

    public double getSubtotal() {
        return guests * pricePerGuest;
    }

    public double getAdjustment() {
        return getTotalPrice() - getSubtotal();
    }

    public boolean isActive() {
        return !status.equals("Cancelled");
    }

    public static boolean isValidStatus(String value) {
        for (String s : STATUSES) {
            if (s.equals(value)) {
                return true;
            }
        }
        return false;
    }

    public int getId() { return id; }
    public String getCustomer() { return customer; }
    public String getContact() { return contact; }
    public String getDestination() { return destination; }
    public LocalDate getTravelDate() { return travelDate; }
    public int getGuests() { return guests; }
    public double getPricePerGuest() { return pricePerGuest; }
    public String getStatus() { return status; }

    public void setStatus(String status) throws InvalidBookingException {
        if (!isValidStatus(status)) {
            throw new InvalidBookingException("Invalid booking status: " + status, "status");
        }
        this.status = status;
    }
}
