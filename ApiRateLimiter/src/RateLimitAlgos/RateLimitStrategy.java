package RateLimitAlgos;

import model.RateLimitResponse;
import model.RateLimitRule;

public interface RateLimitStrategy {
    RateLimitResponse allowRequest(String clientId, RateLimitRule rule);
}
