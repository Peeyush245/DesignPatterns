package model;

public class RateLimitRule {
    private final int maxRequests;
    private final long windowMillis;

    public RateLimitRule(int maxRequests, long windowMillis) {
        this.maxRequests = maxRequests;
        this.windowMillis = windowMillis;
    }

    public int getMaxRequests() { return maxRequests; }
    public long getWindowMillis() { return windowMillis; }
}
