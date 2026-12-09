package com.mycompany.myapp.domain;

import java.util.Random;
import java.util.concurrent.atomic.AtomicLong;

public class SuperMegaLargeTestEntityTestSamples {

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + 2L * Integer.MAX_VALUE);

    public static SuperMegaLargeTestEntity getSuperMegaLargeTestEntitySample1() {
        return new SuperMegaLargeTestEntity().id(1L);
    }

    public static SuperMegaLargeTestEntity getSuperMegaLargeTestEntitySample2() {
        return new SuperMegaLargeTestEntity().id(2L);
    }

    public static SuperMegaLargeTestEntity getSuperMegaLargeTestEntityRandomSampleGenerator() {
        return new SuperMegaLargeTestEntity().id(longCount.incrementAndGet());
    }
}
