package dto;

public class BookingResponse {
    private final String bookingId;
    private final boolean success;
    private final String message;

    public BookingResponse(String bookingId, boolean success, String message) {
        this.bookingId = bookingId;
        this.success = success;
        this.message = message;
    }

    public String getBookingId() { return bookingId; }
    public boolean isSuccess() { return success; }
    public String getMessage() { return message; }

    @Override
    public String toString() {
        return "BookingResponse{" +
                "bookingId='" + bookingId + '\'' +
                ", success=" + success +
                ", message='" + message + '\'' +
                '}';
    }
}
