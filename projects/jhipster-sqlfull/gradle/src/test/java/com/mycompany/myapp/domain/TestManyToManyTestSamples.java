package com.mycompany.myapp.domain;

import java.util.Random;
import java.util.concurrent.atomic.AtomicLong;

public class TestManyToManyTestSamples {

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + 2L * Integer.MAX_VALUE);

    public static TestManyToMany getTestManyToManySample1() {
        return new TestManyToMany().id(1L);
    }

    public static TestManyToMany getTestManyToManySample2() {
        return new TestManyToMany().id(2L);
    }

    public static TestManyToMany getTestManyToManyRandomSampleGenerator() {
        return new TestManyToMany().id(longCount.incrementAndGet());
    }
}
