package com.mycompany.myapp.domain;

import java.util.Random;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicLong;

public class PlaceTestSamples {

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + 2L * Integer.MAX_VALUE);

    public static Place getPlaceSample1() {
        return new Place()
            .id(1L)
            .name("name1")
            .numberOfSeats(1L)
            .shortName("shortName1")
            .colorBackground("colorBackground1")
            .colorText("colorText1");
    }

    public static Place getPlaceSample2() {
        return new Place()
            .id(2L)
            .name("name2")
            .numberOfSeats(2L)
            .shortName("shortName2")
            .colorBackground("colorBackground2")
            .colorText("colorText2");
    }

    public static Place getPlaceRandomSampleGenerator() {
        return new Place()
            .id(longCount.incrementAndGet())
            .name(UUID.randomUUID().toString())
            .numberOfSeats(longCount.incrementAndGet())
            .shortName(UUID.randomUUID().toString())
            .colorBackground(UUID.randomUUID().toString())
            .colorText(UUID.randomUUID().toString());
    }
}
