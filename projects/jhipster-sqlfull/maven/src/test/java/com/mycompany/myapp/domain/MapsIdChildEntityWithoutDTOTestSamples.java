package com.mycompany.myapp.domain;

import java.util.Random;
import java.util.concurrent.atomic.AtomicLong;

public class MapsIdChildEntityWithoutDTOTestSamples {

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + 2L * Integer.MAX_VALUE);

    public static MapsIdChildEntityWithoutDTO getMapsIdChildEntityWithoutDTOSample1() {
        return new MapsIdChildEntityWithoutDTO().id(1L);
    }

    public static MapsIdChildEntityWithoutDTO getMapsIdChildEntityWithoutDTOSample2() {
        return new MapsIdChildEntityWithoutDTO().id(2L);
    }

    public static MapsIdChildEntityWithoutDTO getMapsIdChildEntityWithoutDTORandomSampleGenerator() {
        return new MapsIdChildEntityWithoutDTO().id(longCount.incrementAndGet());
    }
}
