package dto;

import java.util.List;

public class BookingRequest {
    private final String showId;
    private final List<String> seatIds;
    private final String userId;
    private final String paymentToken; // simplistic

    public BookingRequest(String showId, List<String> seatIds, String userId, String paymentToken) {
        this.showId = showId;
        this.seatIds = seatIds;
        this.userId = userId;
        this.paymentToken = paymentToken;
    }

    public String getShowId() { return showId; }
    public List<String> getSeatIds() { return seatIds; }
    public String getUserId() { return userId; }
    public String getPaymentToken() { return paymentToken; }
}
