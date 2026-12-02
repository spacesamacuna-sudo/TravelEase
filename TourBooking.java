package travelease;

import java.time.LocalDate;

public class TourBooking extends Booking {

    public TourBooking(int id, String customer, String contact, String destination,
                       LocalDate travelDate, int guests, double pricePerGuest,
                       String status) throws InvalidBookingException {
        super(id, customer, contact, destination, travelDate, guests, pricePerGuest, status);
    }

    public TourBooking(int id, String customer, String contact, String destination,
                       LocalDate travelDate, int guests, double pricePerGuest)
            throws InvalidBookingException {
        this(id, customer, contact, destination, travelDate, guests, pricePerGuest, "Pending");
    }

    @Override
    public double getTotalPrice() {
        return getSubtotal();
    }

    @Override
    public String getTypeName() {
        return "Standard";
    }

    @Override
    public char getTypeCode() {
        return 'S';
    }

    @Override
    public String getAdjustmentLabel() {
        return "No adjustment";
    }
}
