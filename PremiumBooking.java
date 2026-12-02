package travelease;

import java.time.LocalDate;

public class PremiumBooking extends TourBooking {
    private static final double PREMIUM_RATE = 0.20;

    public PremiumBooking(int id, String customer, String contact, String destination,
                          LocalDate travelDate, int guests, double pricePerGuest,
                          String status) throws InvalidBookingException {
        super(id, customer, contact, destination, travelDate, guests, pricePerGuest, status);
    }

    @Override
    public double getTotalPrice() {
        return super.getTotalPrice() * (1 + PREMIUM_RATE);
    }

    @Override
    public String getTypeName() {
        return "Premium";
    }

    @Override
    public char getTypeCode() {
        return 'P';
    }

    @Override
    public String getAdjustmentLabel() {
        return "Premium upgrade (+20%)";
    }
}
