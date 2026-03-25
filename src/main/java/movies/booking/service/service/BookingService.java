package movies.booking.service.service;


import movies.booking.service.dto.BookingRequest;
import movies.booking.service.dto.LockRequest;
import movies.booking.service.exception.BookingException;
import org.springframework.http.*;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
public class BookingService {

    private final RestTemplate restTemplate;

    public BookingService(RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
    }

    public String book(BookingRequest req) {

        try {
            // 🔐 Get JWT from SecurityContext
            String token = SecurityContextHolder.getContext()
                    .getAuthentication()
                    .getCredentials()
                    .toString();

            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.APPLICATION_JSON);
            headers.set("Authorization", "Bearer " + token);

            LockRequest lockRequest = new LockRequest(
                    req.getShowId(),
                    req.getSeats(),
                    req.getUserId()
            );

            HttpEntity<LockRequest> entity = new HttpEntity<>(lockRequest, headers);

            // 🔹 CALL LOCK
            restTemplate.postForObject(
                    "http://localhost:8081/inventory/lock",
                    entity,
                    String.class
            );

            // 🔹 CALL CONFIRM
            restTemplate.postForObject(
                    "http://localhost:8081/inventory/confirm",
                    entity,
                    String.class
            );

            return "BOOKING SUCCESS";

        } catch (Exception e) {
            throw new BookingException("Booking failed: " + e.getMessage());
        }
    }
}
