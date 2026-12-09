package com.mycompany.myapp.domain;

import java.util.Random;
import java.util.concurrent.atomic.AtomicLong;

public class TestPaginationTestSamples {

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + 2L * Integer.MAX_VALUE);

    public static TestPagination getTestPaginationSample1() {
        return new TestPagination().id(1L);
    }

    public static TestPagination getTestPaginationSample2() {
        return new TestPagination().id(2L);
    }

    public static TestPagination getTestPaginationRandomSampleGenerator() {
        return new TestPagination().id(longCount.incrementAndGet());
    }
}
