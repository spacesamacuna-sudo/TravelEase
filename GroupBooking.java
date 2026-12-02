package travelease;

import java.time.LocalDate;

public class GroupBooking extends TourBooking {
    public static final int MIN_GUESTS = 10;
    private static final double GROUP_DISCOUNT = 0.10;

    public GroupBooking(int id, String customer, String contact, String destination,
                        LocalDate travelDate, int guests, double pricePerGuest,
                        String status) throws InvalidBookingException {
        super(id, customer, contact, destination, travelDate, guests, pricePerGuest, status);
        if (guests < MIN_GUESTS) {
            throw new InvalidBookingException(
                    "Group bookings need at least " + MIN_GUESTS + " guests.", "guests");
        }
    }

    @Override
    public double getTotalPrice() {
        return super.getTotalPrice() * (1 - GROUP_DISCOUNT);
    }

    @Override
    public String getTypeName() {
        return "Group";
    }

    @Override
    public char getTypeCode() {
        return 'G';
    }

    @Override
    public String getAdjustmentLabel() {
        return "Group discount (-10%)";
    }
}
