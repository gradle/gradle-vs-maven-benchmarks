package com.mycompany.myapp.domain;

import java.util.Random;
import java.util.concurrent.atomic.AtomicLong;

public class TestTwoRelationshipsSameEntityTestSamples {

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + 2L * Integer.MAX_VALUE);

    public static TestTwoRelationshipsSameEntity getTestTwoRelationshipsSameEntitySample1() {
        return new TestTwoRelationshipsSameEntity().id(1L);
    }

    public static TestTwoRelationshipsSameEntity getTestTwoRelationshipsSameEntitySample2() {
        return new TestTwoRelationshipsSameEntity().id(2L);
    }

    public static TestTwoRelationshipsSameEntity getTestTwoRelationshipsSameEntityRandomSampleGenerator() {
        return new TestTwoRelationshipsSameEntity().id(longCount.incrementAndGet());
    }
}
