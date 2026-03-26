package movies.booking.service.service;


import com.fasterxml.jackson.databind.ObjectMapper;
import movies.booking.service.dto.BookingRequest;
import movies.booking.service.dto.LockRequest;
import movies.booking.service.exception.BookingException;
import movies.booking.service.exception.ErrorResponse;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.*;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.RestTemplate;

import java.util.Map;

@Service
public class BookingService {

    @Value("${inventory.service.lock.url}")
    private String lockUrl;
    @Value("${inventory.service.confirm.url}")
    private String confirmUrl;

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

            restTemplate.postForObject(
                    lockUrl,
                    entity,
                    String.class
            );
            //ToDo payment Service call to make payment
            restTemplate.postForObject(
                    confirmUrl,
                    entity,
                    String.class
            );

            return "BOOKING SUCCESS";

        } catch (HttpClientErrorException e) {
            throw new BookingException(
                    e.getResponseBodyAsString(),
                    e.getStatusCode().value()
            );

        }
    }
}
