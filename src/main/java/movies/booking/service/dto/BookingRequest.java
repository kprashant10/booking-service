package movies.booking.service.dto;


import java.util.List;

public class BookingRequest {

    private String showId;
    private List<String> seats;
    private String userId;

    // getters/setters

    public String getShowId() {
        return showId;
    }

    public void setShowId(String showId) {
        this.showId = showId;
    }

    public List<String> getSeats() {
        return seats;
    }

    public void setSeats(List<String> seats) {
        this.seats = seats;
    }

    public String getUserId() {
        return userId;
    }

    public void setUserId(String userId) {
        this.userId = userId;
    }
}
