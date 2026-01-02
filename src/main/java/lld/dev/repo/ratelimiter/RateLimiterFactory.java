package lld.dev.repo.ratelimiter;

import lld.dev.repo.ratelimiter.strategy.*;

public class RateLimiterFactory {

    public static RateLimiterStrategy create(String strategyName, int maxRequests, int windowSize) {
        RateLimiterStrategyEnum strategy =
                RateLimiterStrategyEnum.valueOf(strategyName.toUpperCase());

        switch (strategy) {
            case FIXED_WINDOW_COUNTER : return new FixedWindowCounterStrategy(maxRequests, windowSize);
            case SLIDING_WINDOW_LOG : return
                    new SlidingWindowCounterStrategy(maxRequests, windowSize); //swapped because question is not correct
            case SLIDING_WINDOW_COUNTER : return new SlidingWindowLogStrategy(maxRequests, windowSize);
            case TOKEN_BUCKET : return new TokenBucketStrategy(maxRequests, windowSize);
            default: return null;
        }
    }
}
