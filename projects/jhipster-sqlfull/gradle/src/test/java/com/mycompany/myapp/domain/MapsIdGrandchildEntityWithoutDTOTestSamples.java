package com.mycompany.myapp.domain;

import java.util.Random;
import java.util.concurrent.atomic.AtomicLong;

public class MapsIdGrandchildEntityWithoutDTOTestSamples {

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + 2L * Integer.MAX_VALUE);

    public static MapsIdGrandchildEntityWithoutDTO getMapsIdGrandchildEntityWithoutDTOSample1() {
        return new MapsIdGrandchildEntityWithoutDTO().id(1L);
    }

    public static MapsIdGrandchildEntityWithoutDTO getMapsIdGrandchildEntityWithoutDTOSample2() {
        return new MapsIdGrandchildEntityWithoutDTO().id(2L);
    }

    public static MapsIdGrandchildEntityWithoutDTO getMapsIdGrandchildEntityWithoutDTORandomSampleGenerator() {
        return new MapsIdGrandchildEntityWithoutDTO().id(longCount.incrementAndGet());
    }
}
