package com.mycompany.myapp.domain;

import java.util.Random;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicLong;

public class MapsIdParentEntityWithDTOTestSamples {

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + 2L * Integer.MAX_VALUE);

    public static MapsIdParentEntityWithDTO getMapsIdParentEntityWithDTOSample1() {
        return new MapsIdParentEntityWithDTO().id(1L).name("name1");
    }

    public static MapsIdParentEntityWithDTO getMapsIdParentEntityWithDTOSample2() {
        return new MapsIdParentEntityWithDTO().id(2L).name("name2");
    }

    public static MapsIdParentEntityWithDTO getMapsIdParentEntityWithDTORandomSampleGenerator() {
        return new MapsIdParentEntityWithDTO().id(longCount.incrementAndGet()).name(UUID.randomUUID().toString());
    }
}
