package com.mycompany.myapp.domain;

import java.util.Random;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicLong;

public class JpaFilteringRelationshipTestSamples {

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + 2L * Integer.MAX_VALUE);

    public static JpaFilteringRelationship getJpaFilteringRelationshipSample1() {
        return new JpaFilteringRelationship().id(1L).createdBy("createdBy1");
    }

    public static JpaFilteringRelationship getJpaFilteringRelationshipSample2() {
        return new JpaFilteringRelationship().id(2L).createdBy("createdBy2");
    }

    public static JpaFilteringRelationship getJpaFilteringRelationshipRandomSampleGenerator() {
        return new JpaFilteringRelationship().id(longCount.incrementAndGet()).createdBy(UUID.randomUUID().toString());
    }
}
