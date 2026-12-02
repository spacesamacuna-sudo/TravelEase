package travelease;



public class InvalidBookingException extends Exception {
    private static final long serialVersionUID = 1L;
    private final String field;

    public InvalidBookingException(String message, String field) {
        super(message);
        this.field = field;
    }

    public String getField() {
        return field;
    }
}
