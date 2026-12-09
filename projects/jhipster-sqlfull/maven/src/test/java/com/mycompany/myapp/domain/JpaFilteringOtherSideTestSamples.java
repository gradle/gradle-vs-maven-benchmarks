package com.mycompany.myapp.domain;

import java.util.Random;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicLong;

public class JpaFilteringOtherSideTestSamples {

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + 2L * Integer.MAX_VALUE);

    public static JpaFilteringOtherSide getJpaFilteringOtherSideSample1() {
        return new JpaFilteringOtherSide().id(1L).createdBy("createdBy1");
    }

    public static JpaFilteringOtherSide getJpaFilteringOtherSideSample2() {
        return new JpaFilteringOtherSide().id(2L).createdBy("createdBy2");
    }

    public static JpaFilteringOtherSide getJpaFilteringOtherSideRandomSampleGenerator() {
        return new JpaFilteringOtherSide().id(longCount.incrementAndGet()).createdBy(UUID.randomUUID().toString());
    }
}
