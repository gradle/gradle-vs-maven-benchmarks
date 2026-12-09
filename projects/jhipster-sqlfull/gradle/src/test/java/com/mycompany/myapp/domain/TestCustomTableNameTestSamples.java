package com.mycompany.myapp.domain;

import java.util.Random;
import java.util.concurrent.atomic.AtomicLong;

public class TestCustomTableNameTestSamples {

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + 2L * Integer.MAX_VALUE);

    public static TestCustomTableName getTestCustomTableNameSample1() {
        return new TestCustomTableName().id(1L);
    }

    public static TestCustomTableName getTestCustomTableNameSample2() {
        return new TestCustomTableName().id(2L);
    }

    public static TestCustomTableName getTestCustomTableNameRandomSampleGenerator() {
        return new TestCustomTableName().id(longCount.incrementAndGet());
    }
}
