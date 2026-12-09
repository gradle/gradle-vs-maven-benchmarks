package com.mycompany.myapp.domain;

import java.util.Random;
import java.util.concurrent.atomic.AtomicLong;

public class TestInfiniteScrollTestSamples {

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + 2L * Integer.MAX_VALUE);

    public static TestInfiniteScroll getTestInfiniteScrollSample1() {
        return new TestInfiniteScroll().id(1L);
    }

    public static TestInfiniteScroll getTestInfiniteScrollSample2() {
        return new TestInfiniteScroll().id(2L);
    }

    public static TestInfiniteScroll getTestInfiniteScrollRandomSampleGenerator() {
        return new TestInfiniteScroll().id(longCount.incrementAndGet());
    }
}
