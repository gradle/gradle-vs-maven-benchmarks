package com.mycompany.myapp.domain;

import java.util.Random;
import java.util.concurrent.atomic.AtomicLong;

public class TestOneToOneTestSamples {

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + 2L * Integer.MAX_VALUE);

    public static TestOneToOne getTestOneToOneSample1() {
        return new TestOneToOne().id(1L);
    }

    public static TestOneToOne getTestOneToOneSample2() {
        return new TestOneToOne().id(2L);
    }

    public static TestOneToOne getTestOneToOneRandomSampleGenerator() {
        return new TestOneToOne().id(longCount.incrementAndGet());
    }
}
