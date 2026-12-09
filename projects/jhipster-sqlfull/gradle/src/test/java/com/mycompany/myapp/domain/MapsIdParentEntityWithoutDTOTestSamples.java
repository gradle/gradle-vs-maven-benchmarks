package com.mycompany.myapp.domain;

import java.util.Random;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicLong;

public class MapsIdParentEntityWithoutDTOTestSamples {

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + 2L * Integer.MAX_VALUE);

    public static MapsIdParentEntityWithoutDTO getMapsIdParentEntityWithoutDTOSample1() {
        return new MapsIdParentEntityWithoutDTO().id(1L).name("name1");
    }

    public static MapsIdParentEntityWithoutDTO getMapsIdParentEntityWithoutDTOSample2() {
        return new MapsIdParentEntityWithoutDTO().id(2L).name("name2");
    }

    public static MapsIdParentEntityWithoutDTO getMapsIdParentEntityWithoutDTORandomSampleGenerator() {
        return new MapsIdParentEntityWithoutDTO().id(longCount.incrementAndGet()).name(UUID.randomUUID().toString());
    }
}
