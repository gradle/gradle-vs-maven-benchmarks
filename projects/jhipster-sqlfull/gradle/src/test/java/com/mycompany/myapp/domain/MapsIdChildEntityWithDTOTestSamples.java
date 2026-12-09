package com.mycompany.myapp.domain;

import java.util.Random;
import java.util.concurrent.atomic.AtomicLong;

public class MapsIdChildEntityWithDTOTestSamples {

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + 2L * Integer.MAX_VALUE);

    public static MapsIdChildEntityWithDTO getMapsIdChildEntityWithDTOSample1() {
        return new MapsIdChildEntityWithDTO().id(1L);
    }

    public static MapsIdChildEntityWithDTO getMapsIdChildEntityWithDTOSample2() {
        return new MapsIdChildEntityWithDTO().id(2L);
    }

    public static MapsIdChildEntityWithDTO getMapsIdChildEntityWithDTORandomSampleGenerator() {
        return new MapsIdChildEntityWithDTO().id(longCount.incrementAndGet());
    }
}
