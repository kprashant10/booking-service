package movies.booking.service.exception;


import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(BookingException.class)
    public ResponseEntity<String> handleBooking(BookingException ex) {
        return new ResponseEntity<>(
                ex.getMessage(),
                HttpStatus.valueOf(ex.getStatus())
        );
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ErrorResponse> handleGeneric(Exception ex) {

        return new ResponseEntity<>(
                new ErrorResponse("Internal Server Error", 500),
                HttpStatus.INTERNAL_SERVER_ERROR
        );
    }
}