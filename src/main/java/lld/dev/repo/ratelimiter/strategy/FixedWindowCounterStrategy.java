package lld.dev.repo.ratelimiter.strategy;

import java.util.HashMap;
import java.util.Map;

public class FixedWindowCounterStrategy implements RateLimiterStrategy {

    private final int maxRequests;
    private final int windowSize;
    private final Map<Integer, Integer> counter = new HashMap<>();

    public int getMaxRequests() {
        return maxRequests;
    }

    public int getWindowSize() {
        return windowSize;
    }

    public FixedWindowCounterStrategy(int maxRequests, int windowSize) {
        this.maxRequests = maxRequests;
        this.windowSize = windowSize;
    }

    @Override
    public boolean isAllowed(int timestamp) {
        int window = (timestamp-1) / windowSize;
        int count = counter.getOrDefault(window, 0);

        if (count >= maxRequests) return false;

        counter.put(window, count + 1);
        return true;
    }
}