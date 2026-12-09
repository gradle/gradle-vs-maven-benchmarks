package com.mycompany.myapp.domain;

import java.util.Random;
import java.util.concurrent.atomic.AtomicLong;

public class TestServiceClassTestSamples {

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + 2L * Integer.MAX_VALUE);

    public static TestServiceClass getTestServiceClassSample1() {
        return new TestServiceClass().id(1L);
    }

    public static TestServiceClass getTestServiceClassSample2() {
        return new TestServiceClass().id(2L);
    }

    public static TestServiceClass getTestServiceClassRandomSampleGenerator() {
        return new TestServiceClass().id(longCount.incrementAndGet());
    }
}
