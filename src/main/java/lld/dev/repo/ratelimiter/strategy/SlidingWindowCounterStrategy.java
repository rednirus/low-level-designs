package lld.dev.repo.ratelimiter.strategy;

import java.util.HashMap;
import java.util.Map;

public class SlidingWindowCounterStrategy implements RateLimiterStrategy {

    private final int maxRequests;
    private final int windowSize;
    private final Map<Integer, Integer> buckets = new HashMap<>();

    public SlidingWindowCounterStrategy(int maxRequests, int windowSize) {
        this.maxRequests = maxRequests;
        this.windowSize = windowSize;
    }

    @Override
    public boolean isAllowed(int timestamp) {
        int currentWindow = timestamp / windowSize;
        int prevWindow = currentWindow - 1;

        int currCount = buckets.getOrDefault(currentWindow, 0);
        int prevCount = buckets.getOrDefault(prevWindow, 0);

        double elapsed = timestamp % windowSize;
        double prevWeight = (windowSize - elapsed) / windowSize;

        double estimated = currCount + prevCount * prevWeight;

        if (estimated >= maxRequests) return false;

        buckets.put(currentWindow, currCount + 1);
        return true;
    }
}

