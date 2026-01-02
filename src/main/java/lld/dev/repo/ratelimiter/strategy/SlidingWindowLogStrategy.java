package lld.dev.repo.ratelimiter.strategy;

import java.util.ArrayDeque;
import java.util.Deque;

public class SlidingWindowLogStrategy implements RateLimiterStrategy {

    private final int maxRequests;
    private final int windowSize;
    private final Deque<Integer> log = new ArrayDeque<>();

    public SlidingWindowLogStrategy(int maxRequests, int windowSize) {
        this.maxRequests = maxRequests;
        this.windowSize = windowSize;
    }

    @Override
    public boolean isAllowed(int timestamp) {
        int windowStart = timestamp - windowSize + 1;

        while (!log.isEmpty() && log.peekFirst() < windowStart) {
            log.pollFirst();
        }

        if (log.size() >= maxRequests) return false;

        log.addLast(timestamp);
        return true;
    }
}
