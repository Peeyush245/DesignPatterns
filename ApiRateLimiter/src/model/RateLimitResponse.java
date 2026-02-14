package model;

public class RateLimitResponse {
    boolean allowed;
    long retryAfterMillis;

    public RateLimitResponse(boolean allowed, long retryAfterMillis) {
        this.allowed = allowed;
        this.retryAfterMillis = retryAfterMillis;
    }

    @Override
    public String toString() {
        return allowed ? "ALLOWED" : "BLOCKED retry after " + retryAfterMillis + " ms";
    }
}
