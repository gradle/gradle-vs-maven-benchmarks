package com.mycompany.myapp.domain;

import java.util.Random;
import java.util.concurrent.atomic.AtomicLong;

public class TestManyRelPaginDTOTestSamples {

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + 2L * Integer.MAX_VALUE);

    public static TestManyRelPaginDTO getTestManyRelPaginDTOSample1() {
        return new TestManyRelPaginDTO().id(1L);
    }

    public static TestManyRelPaginDTO getTestManyRelPaginDTOSample2() {
        return new TestManyRelPaginDTO().id(2L);
    }

    public static TestManyRelPaginDTO getTestManyRelPaginDTORandomSampleGenerator() {
        return new TestManyRelPaginDTO().id(longCount.incrementAndGet());
    }
}
