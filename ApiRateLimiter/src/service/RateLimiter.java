package service;

import RateLimitAlgos.RateLimitStrategy;
import model.RateLimitResponse;
import model.RateLimitRule;

public class RateLimiter {
    private final RateLimitStrategy strategy;
    private final RateLimitRule rule;

    public RateLimiter(RateLimitStrategy strategy, RateLimitRule rule) {
        this.strategy = strategy;
        this.rule = rule;
    }

    public RateLimitResponse allow(String clientId) {
        return strategy.allowRequest(clientId, rule);
    }
}
