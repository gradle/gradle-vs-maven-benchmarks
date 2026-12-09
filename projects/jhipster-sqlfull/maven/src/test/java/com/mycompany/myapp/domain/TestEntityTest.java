package com.mycompany.myapp.domain;

import static com.mycompany.myapp.domain.TestCustomTableNameTestSamples.*;
import static com.mycompany.myapp.domain.TestEntityTestSamples.*;
import static com.mycompany.myapp.domain.TestManyToManyTestSamples.*;
import static com.mycompany.myapp.domain.TestManyToOneTestSamples.*;
import static com.mycompany.myapp.domain.TestOneToOneTestSamples.*;
import static com.mycompany.myapp.domain.TestTwoRelationshipsSameEntityTestSamples.*;
import static org.assertj.core.api.Assertions.assertThat;

import com.mycompany.myapp.web.rest.TestUtil;
import java.util.HashSet;
import java.util.Set;
import org.junit.jupiter.api.Test;

class TestEntityTest {

    @Test
    void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(TestEntity.class);
        TestEntity testEntity1 = getTestEntitySample1();
        TestEntity testEntity2 = new TestEntity();
        assertThat(testEntity1).isNotEqualTo(testEntity2);

        testEntity2.setId(testEntity1.getId());
        assertThat(testEntity1).isEqualTo(testEntity2);

        testEntity2 = getTestEntitySample2();
        assertThat(testEntity1).isNotEqualTo(testEntity2);
    }

    @Test
    void testManyToOneTest() {
        TestEntity testEntity = getTestEntityRandomSampleGenerator();
        TestManyToOne testManyToOneBack = getTestManyToOneRandomSampleGenerator();

        testEntity.addTestManyToOne(testManyToOneBack);
        assertThat(testEntity.getTestManyToOnes()).containsOnly(testManyToOneBack);
        assertThat(testManyToOneBack.getTestEntity()).isEqualTo(testEntity);

        testEntity.removeTestManyToOne(testManyToOneBack);
        assertThat(testEntity.getTestManyToOnes()).doesNotContain(testManyToOneBack);
        assertThat(testManyToOneBack.getTestEntity()).isNull();

        testEntity.testManyToOnes(new HashSet<>(Set.of(testManyToOneBack)));
        assertThat(testEntity.getTestManyToOnes()).containsOnly(testManyToOneBack);
        assertThat(testManyToOneBack.getTestEntity()).isEqualTo(testEntity);

        testEntity.setTestManyToOnes(new HashSet<>());
        assertThat(testEntity.getTestManyToOnes()).doesNotContain(testManyToOneBack);
        assertThat(testManyToOneBack.getTestEntity()).isNull();
    }

    @Test
    void testManyToManyTest() {
        TestEntity testEntity = getTestEntityRandomSampleGenerator();
        TestManyToMany testManyToManyBack = getTestManyToManyRandomSampleGenerator();

        testEntity.addTestManyToMany(testManyToManyBack);
        assertThat(testEntity.getTestManyToManies()).containsOnly(testManyToManyBack);
        assertThat(testManyToManyBack.getTestEntities()).containsOnly(testEntity);

        testEntity.removeTestManyToMany(testManyToManyBack);
        assertThat(testEntity.getTestManyToManies()).doesNotContain(testManyToManyBack);
        assertThat(testManyToManyBack.getTestEntities()).doesNotContain(testEntity);

        testEntity.testManyToManies(new HashSet<>(Set.of(testManyToManyBack)));
        assertThat(testEntity.getTestManyToManies()).containsOnly(testManyToManyBack);
        assertThat(testManyToManyBack.getTestEntities()).containsOnly(testEntity);

        testEntity.setTestManyToManies(new HashSet<>());
        assertThat(testEntity.getTestManyToManies()).doesNotContain(testManyToManyBack);
        assertThat(testManyToManyBack.getTestEntities()).doesNotContain(testEntity);
    }

    @Test
    void testOneToOneTest() {
        TestEntity testEntity = getTestEntityRandomSampleGenerator();
        TestOneToOne testOneToOneBack = getTestOneToOneRandomSampleGenerator();

        testEntity.setTestOneToOne(testOneToOneBack);
        assertThat(testEntity.getTestOneToOne()).isEqualTo(testOneToOneBack);
        assertThat(testOneToOneBack.getTestEntity()).isEqualTo(testEntity);

        testEntity.testOneToOne(null);
        assertThat(testEntity.getTestOneToOne()).isNull();
        assertThat(testOneToOneBack.getTestEntity()).isNull();
    }

    @Test
    void testCustomTableNameTest() {
        TestEntity testEntity = getTestEntityRandomSampleGenerator();
        TestCustomTableName testCustomTableNameBack = getTestCustomTableNameRandomSampleGenerator();

        testEntity.addTestCustomTableName(testCustomTableNameBack);
        assertThat(testEntity.getTestCustomTableNames()).containsOnly(testCustomTableNameBack);
        assertThat(testCustomTableNameBack.getTestEntity()).isEqualTo(testEntity);

        testEntity.removeTestCustomTableName(testCustomTableNameBack);
        assertThat(testEntity.getTestCustomTableNames()).doesNotContain(testCustomTableNameBack);
        assertThat(testCustomTableNameBack.getTestEntity()).isNull();

        testEntity.testCustomTableNames(new HashSet<>(Set.of(testCustomTableNameBack)));
        assertThat(testEntity.getTestCustomTableNames()).containsOnly(testCustomTableNameBack);
        assertThat(testCustomTableNameBack.getTestEntity()).isEqualTo(testEntity);

        testEntity.setTestCustomTableNames(new HashSet<>());
        assertThat(testEntity.getTestCustomTableNames()).doesNotContain(testCustomTableNameBack);
        assertThat(testCustomTableNameBack.getTestEntity()).isNull();
    }

    @Test
    void firstTestTwoRelationshipsSameEntityTest() {
        TestEntity testEntity = getTestEntityRandomSampleGenerator();
        TestTwoRelationshipsSameEntity testTwoRelationshipsSameEntityBack = getTestTwoRelationshipsSameEntityRandomSampleGenerator();

        testEntity.addFirstTestTwoRelationshipsSameEntity(testTwoRelationshipsSameEntityBack);
        assertThat(testEntity.getFirstTestTwoRelationshipsSameEntities()).containsOnly(testTwoRelationshipsSameEntityBack);
        assertThat(testTwoRelationshipsSameEntityBack.getFirstRelationship()).isEqualTo(testEntity);

        testEntity.removeFirstTestTwoRelationshipsSameEntity(testTwoRelationshipsSameEntityBack);
        assertThat(testEntity.getFirstTestTwoRelationshipsSameEntities()).doesNotContain(testTwoRelationshipsSameEntityBack);
        assertThat(testTwoRelationshipsSameEntityBack.getFirstRelationship()).isNull();

        testEntity.firstTestTwoRelationshipsSameEntities(new HashSet<>(Set.of(testTwoRelationshipsSameEntityBack)));
        assertThat(testEntity.getFirstTestTwoRelationshipsSameEntities()).containsOnly(testTwoRelationshipsSameEntityBack);
        assertThat(testTwoRelationshipsSameEntityBack.getFirstRelationship()).isEqualTo(testEntity);

        testEntity.setFirstTestTwoRelationshipsSameEntities(new HashSet<>());
        assertThat(testEntity.getFirstTestTwoRelationshipsSameEntities()).doesNotContain(testTwoRelationshipsSameEntityBack);
        assertThat(testTwoRelationshipsSameEntityBack.getFirstRelationship()).isNull();
    }

    @Test
    void secondTestTwoRelationshipsSameEntityTest() {
        TestEntity testEntity = getTestEntityRandomSampleGenerator();
        TestTwoRelationshipsSameEntity testTwoRelationshipsSameEntityBack = getTestTwoRelationshipsSameEntityRandomSampleGenerator();

        testEntity.addSecondTestTwoRelationshipsSameEntity(testTwoRelationshipsSameEntityBack);
        assertThat(testEntity.getSecondTestTwoRelationshipsSameEntities()).containsOnly(testTwoRelationshipsSameEntityBack);
        assertThat(testTwoRelationshipsSameEntityBack.getSecondRelationship()).isEqualTo(testEntity);

        testEntity.removeSecondTestTwoRelationshipsSameEntity(testTwoRelationshipsSameEntityBack);
        assertThat(testEntity.getSecondTestTwoRelationshipsSameEntities()).doesNotContain(testTwoRelationshipsSameEntityBack);
        assertThat(testTwoRelationshipsSameEntityBack.getSecondRelationship()).isNull();

        testEntity.secondTestTwoRelationshipsSameEntities(new HashSet<>(Set.of(testTwoRelationshipsSameEntityBack)));
        assertThat(testEntity.getSecondTestTwoRelationshipsSameEntities()).containsOnly(testTwoRelationshipsSameEntityBack);
        assertThat(testTwoRelationshipsSameEntityBack.getSecondRelationship()).isEqualTo(testEntity);

        testEntity.setSecondTestTwoRelationshipsSameEntities(new HashSet<>());
        assertThat(testEntity.getSecondTestTwoRelationshipsSameEntities()).doesNotContain(testTwoRelationshipsSameEntityBack);
        assertThat(testTwoRelationshipsSameEntityBack.getSecondRelationship()).isNull();
    }
}
