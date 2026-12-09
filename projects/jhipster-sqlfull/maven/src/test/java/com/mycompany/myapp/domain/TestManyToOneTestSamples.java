package com.mycompany.myapp.domain;

import java.util.Random;
import java.util.concurrent.atomic.AtomicLong;

public class TestManyToOneTestSamples {

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + 2L * Integer.MAX_VALUE);

    public static TestManyToOne getTestManyToOneSample1() {
        return new TestManyToOne().id(1L);
    }

    public static TestManyToOne getTestManyToOneSample2() {
        return new TestManyToOne().id(2L);
    }

    public static TestManyToOne getTestManyToOneRandomSampleGenerator() {
        return new TestManyToOne().id(longCount.incrementAndGet());
    }
}
