package lld.dev.repo.ratelimiter;

import lld.dev.repo.ratelimiter.strategy.RateLimiterStrategy;

import java.util.HashMap;
import java.util.Map;

public class RateLimiter {

    private final Map<String, RateLimiterStrategy> resourceMap = new HashMap<>();

    public void addResource(String resourceId, String strategyName, int maxRequests, int windowSize) {
        RateLimiterStrategy strategy =
                RateLimiterFactory.create(strategyName, maxRequests, windowSize);

        if (strategy == null) {
            throw new IllegalArgumentException("Unknown strategy: " + strategyName);
        }
        resourceMap.put(resourceId, strategy);
    }

   //visible for testing
    public RateLimiterStrategy getStrategy(String resourceId){
        return resourceMap.get(resourceId);
    }
    public boolean isAllowed(String resourceId, int timestamp) {
        RateLimiterStrategy strategy = resourceMap.get(resourceId);
        if (strategy == null) {
            throw new IllegalArgumentException("No limiter for resource: " + resourceId);
        }
        return strategy.isAllowed(timestamp);
    }
}