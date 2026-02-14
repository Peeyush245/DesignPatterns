package RateLimitAlgos;

import model.RateLimitResponse;
import model.RateLimitRule;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class SlidingWindowStrategy implements RateLimitStrategy {

    private final Map<String, Deque<Long>> map = new ConcurrentHashMap<>();

    @Override
    public synchronized RateLimitResponse allowRequest(String clientId, RateLimitRule rule) {
        long now = System.currentTimeMillis();
        map.putIfAbsent(clientId, new ArrayDeque<>());
        Deque<Long> queue = map.get(clientId);

        while (!queue.isEmpty() && now - queue.peekFirst() >= rule.getWindowMillis()) {
            queue.pollFirst();
        }

        if (queue.size() < rule.getMaxRequests()) {
            queue.addLast(now);
            return new RateLimitResponse(true, 0);
        }

        long retry = rule.getWindowMillis() - (now - queue.peekFirst());
        return new RateLimitResponse(false, retry);
    }
}
