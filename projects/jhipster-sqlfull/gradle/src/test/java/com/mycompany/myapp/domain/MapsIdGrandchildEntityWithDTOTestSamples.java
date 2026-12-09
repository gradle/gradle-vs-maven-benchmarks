package com.mycompany.myapp.domain;

import java.util.Random;
import java.util.concurrent.atomic.AtomicLong;

public class MapsIdGrandchildEntityWithDTOTestSamples {

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + 2L * Integer.MAX_VALUE);

    public static MapsIdGrandchildEntityWithDTO getMapsIdGrandchildEntityWithDTOSample1() {
        return new MapsIdGrandchildEntityWithDTO().id(1L);
    }

    public static MapsIdGrandchildEntityWithDTO getMapsIdGrandchildEntityWithDTOSample2() {
        return new MapsIdGrandchildEntityWithDTO().id(2L);
    }

    public static MapsIdGrandchildEntityWithDTO getMapsIdGrandchildEntityWithDTORandomSampleGenerator() {
        return new MapsIdGrandchildEntityWithDTO().id(longCount.incrementAndGet());
    }
}
