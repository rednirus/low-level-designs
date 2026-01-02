package lld.dev.repo.ratelimiter.strategy;

public class TokenBucketStrategy implements RateLimiterStrategy {

    private final int capacity;
    private final int refillRate; // tokens per second

    private double tokens;
    private int lastTimestamp;

    public TokenBucketStrategy(int maxRequests, int windowSize) {
        capacity = maxRequests;
        refillRate = windowSize;
        tokens = capacity;
        lastTimestamp = 0;
    }

    @Override
    public boolean isAllowed(int timestamp) {
        refill(timestamp);

        if (tokens >= 1) {
            tokens -= 1;
            return true;
        }
        return false;
    }

    private void refill(int timestamp) {
        int elapsed = timestamp - lastTimestamp;
        if (elapsed <= 0) return;

        tokens = Math.min(capacity, tokens + elapsed * refillRate);
        lastTimestamp = timestamp;
    }
}

