package lld.dev.repo.ratelimiter.strategy;

public enum RateLimiterStrategyEnum {
    FIXED_WINDOW_COUNTER,
    SLIDING_WINDOW_LOG,
    SLIDING_WINDOW_COUNTER,
    TOKEN_BUCKET
}