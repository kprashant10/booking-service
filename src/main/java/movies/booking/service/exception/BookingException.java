package movies.booking.service.exception;

public class BookingException extends RuntimeException {

    private final int status;

    public BookingException(String body, int status) {
        super(body);
        this.status = status;
    }

    public int getStatus() {
        return status;
    }
}