package com.mycompany.myapp.domain;

import java.util.Random;
import java.util.concurrent.atomic.AtomicLong;

public class TestMapstructTestSamples {

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + 2L * Integer.MAX_VALUE);

    public static TestMapstruct getTestMapstructSample1() {
        return new TestMapstruct().id(1L);
    }

    public static TestMapstruct getTestMapstructSample2() {
        return new TestMapstruct().id(2L);
    }

    public static TestMapstruct getTestMapstructRandomSampleGenerator() {
        return new TestMapstruct().id(longCount.incrementAndGet());
    }
}
