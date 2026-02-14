package model;

import java.time.LocalDateTime;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.locks.ReentrantLock;

public class Show {
    private final String id;
    private final String movieId;
    private final String screenId;
    private final LocalDateTime startTime;
    // seats by seatId
    private final Map<String, Seat> seats = new ConcurrentHashMap<>();
    // seat availability
    private final Map<String, AtomicBoolean> seatAvailable = new ConcurrentHashMap<>();
    // lock that serializes seat allocation for the show (coarse-grained per-show locking)
    private final ReentrantLock lock = new ReentrantLock(true);

    public Show(String id, String movieId, String screenId, LocalDateTime startTime) {
        this.id = id;
        this.movieId = movieId;
        this.screenId = screenId;
        this.startTime = startTime;
    }

    public String getId() { return id; }
    public String getMovieId() { return movieId; }
    public String getScreenId() { return screenId; }
    public LocalDateTime getStartTime() { return startTime; }

    public Map<String, Seat> getSeats() { return seats; }
    public Map<String, AtomicBoolean> getSeatAvailable() { return seatAvailable; }
    public ReentrantLock getLock() { return lock; }

    public void addSeat(Seat seat) {
        seats.put(seat.getId(), seat);
        seatAvailable.putIfAbsent(seat.getId(), new AtomicBoolean(true));
    }

    public void removeSeat(String seatId) {
        seats.remove(seatId);
        seatAvailable.remove(seatId);
    }
}
