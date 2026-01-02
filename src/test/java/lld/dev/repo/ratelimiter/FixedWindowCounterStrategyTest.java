package lld.dev.repo.ratelimiter;

import lld.dev.repo.ratelimiter.strategy.FixedWindowCounterStrategy;
import lld.dev.repo.ratelimiter.strategy.RateLimiterStrategy;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class FixedWindowCounterStrategyTest {
    RateLimiter rateLimiter;

    @BeforeEach
    public void setUp(){
        rateLimiter =  new RateLimiter();
    }

    @Test
    public void testAddResource(){
        String resourceId = "api1";
        rateLimiter.addResource(resourceId, "fixed_window_counter", 2, 5);
        RateLimiterStrategy rateLimiterStrategy = rateLimiter.getStrategy(resourceId);
        Assertions.assertInstanceOf(FixedWindowCounterStrategy.class, rateLimiterStrategy);
        FixedWindowCounterStrategy fixedWindowCounterStrategy = (FixedWindowCounterStrategy) rateLimiterStrategy;
        Assertions.assertEquals(5, fixedWindowCounterStrategy.getWindowSize());
        Assertions.assertEquals(2, fixedWindowCounterStrategy.getMaxRequests());
    }

    @Test
    public void test3rdReqShouldNotBeAllowed(){
        String resourceId = "api1";
        rateLimiter.addResource(resourceId, "fixed_window_counter", 2, 5);
        Assertions.assertTrue(rateLimiter.isAllowed(resourceId, 1));
        Assertions.assertTrue(rateLimiter.isAllowed(resourceId, 2));
        Assertions.assertFalse(rateLimiter.isAllowed(resourceId, 3));
    }

    @Test
    public void test6thReqShouldBeAllowed(){
        String resourceId = "api1";
        rateLimiter.addResource(resourceId, "fixed_window_counter", 2, 5);
        Assertions.assertTrue(rateLimiter.isAllowed(resourceId, 1));
        Assertions.assertTrue(rateLimiter.isAllowed(resourceId, 2));
        //disallow next 3
        Assertions.assertFalse(rateLimiter.isAllowed(resourceId, 3));
        Assertions.assertFalse(rateLimiter.isAllowed(resourceId, 4));
        Assertions.assertFalse(rateLimiter.isAllowed(resourceId, 5));
        Assertions.assertTrue(rateLimiter.isAllowed(resourceId, 6));
    }
}
