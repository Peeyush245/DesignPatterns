package model;

import model.enums.BookingStatus;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Objects;

public class Booking {
    private final String id;
    private final String showId;
    private final List<String> seatIds;
    private final double amount;
    private BookingStatus status;
    private final LocalDateTime createdAt;

    public Booking(String id, String showId, List<String> seatIds, double amount) {
        this.id = id;
        this.showId = showId;
        this.seatIds = seatIds;
        this.amount = amount;
        this.status = BookingStatus.BOOKED;
        this.createdAt = LocalDateTime.now();
    }

    public String getId() { return id; }
    public String getShowId() { return showId; }
    public List<String> getSeatIds() { return seatIds; }
    public double getAmount() { return amount; }
    public BookingStatus getStatus() { return status; }
    public void setStatus(BookingStatus status) { this.status = status; }
    public LocalDateTime getCreatedAt() { return createdAt; }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Booking that = (Booking) o;
        return Objects.equals(id, that.id);
    }

    @Override
    public int hashCode() { return Objects.hash(id); }
}
