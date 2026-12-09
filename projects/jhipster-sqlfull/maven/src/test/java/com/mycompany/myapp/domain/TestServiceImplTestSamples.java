package com.mycompany.myapp.domain;

import java.util.Random;
import java.util.concurrent.atomic.AtomicLong;

public class TestServiceImplTestSamples {

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + 2L * Integer.MAX_VALUE);

    public static TestServiceImpl getTestServiceImplSample1() {
        return new TestServiceImpl().id(1L);
    }

    public static TestServiceImpl getTestServiceImplSample2() {
        return new TestServiceImpl().id(2L);
    }

    public static TestServiceImpl getTestServiceImplRandomSampleGenerator() {
        return new TestServiceImpl().id(longCount.incrementAndGet());
    }
}
