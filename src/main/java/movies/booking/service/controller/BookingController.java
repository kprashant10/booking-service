package movies.booking.service.controller;


import movies.booking.service.dto.BookingRequest;
import movies.booking.service.service.BookingService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/bookings")
public class BookingController {

    private final BookingService service;

    public BookingController(BookingService service) {
        this.service = service;
    }

    @PostMapping
    public String book(@RequestBody BookingRequest request) {
        return service.book(request);
    }
}
