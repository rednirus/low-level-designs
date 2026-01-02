package lld.dev.repo.ratelimiter.strategy;

public interface RateLimiterStrategy {
    boolean isAllowed(int timestamp);
}
