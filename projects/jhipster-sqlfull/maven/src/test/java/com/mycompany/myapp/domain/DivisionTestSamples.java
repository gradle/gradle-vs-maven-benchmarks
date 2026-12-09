package com.mycompany.myapp.domain;

import java.util.Random;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicLong;

public class DivisionTestSamples {

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + 2L * Integer.MAX_VALUE);

    public static Division getDivisionSample1() {
        return new Division()
            .id(1L)
            .name("name1")
            .shortName("shortName1")
            .numberOfPeople(1L)
            .colorBackground("colorBackground1")
            .colorText("colorText1");
    }

    public static Division getDivisionSample2() {
        return new Division()
            .id(2L)
            .name("name2")
            .shortName("shortName2")
            .numberOfPeople(2L)
            .colorBackground("colorBackground2")
            .colorText("colorText2");
    }

    public static Division getDivisionRandomSampleGenerator() {
        return new Division()
            .id(longCount.incrementAndGet())
            .name(UUID.randomUUID().toString())
            .shortName(UUID.randomUUID().toString())
            .numberOfPeople(longCount.incrementAndGet())
            .colorBackground(UUID.randomUUID().toString())
            .colorText(UUID.randomUUID().toString());
    }
}
