package com.mycompany.myapp.domain;

import static com.mycompany.myapp.domain.SuperMegaLargeTestEntityTestSamples.*;
import static com.mycompany.myapp.domain.TestCustomTableNameTestSamples.*;
import static com.mycompany.myapp.domain.TestEntityTestSamples.*;
import static com.mycompany.myapp.domain.TestManyToManyTestSamples.*;
import static com.mycompany.myapp.domain.TestManyToOneTestSamples.*;
import static com.mycompany.myapp.domain.TestOneToOneTestSamples.*;
import static org.assertj.core.api.Assertions.assertThat;

import com.mycompany.myapp.web.rest.TestUtil;
import java.util.HashSet;
import java.util.Set;
import org.junit.jupiter.api.Test;

class TestCustomTableNameTest {

    @Test
    void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(TestCustomTableName.class);
        TestCustomTableName testCustomTableName1 = getTestCustomTableNameSample1();
        TestCustomTableName testCustomTableName2 = new TestCustomTableName();
        assertThat(testCustomTableName1).isNotEqualTo(testCustomTableName2);

        testCustomTableName2.setId(testCustomTableName1.getId());
        assertThat(testCustomTableName1).isEqualTo(testCustomTableName2);

        testCustomTableName2 = getTestCustomTableNameSample2();
        assertThat(testCustomTableName1).isNotEqualTo(testCustomTableName2);
    }

    @Test
    void testManyToOneTest() {
        TestCustomTableName testCustomTableName = getTestCustomTableNameRandomSampleGenerator();
        TestManyToOne testManyToOneBack = getTestManyToOneRandomSampleGenerator();

        testCustomTableName.addTestManyToOne(testManyToOneBack);
        assertThat(testCustomTableName.getTestManyToOnes()).containsOnly(testManyToOneBack);
        assertThat(testManyToOneBack.getTestCustomTableName()).isEqualTo(testCustomTableName);

        testCustomTableName.removeTestManyToOne(testManyToOneBack);
        assertThat(testCustomTableName.getTestManyToOnes()).doesNotContain(testManyToOneBack);
        assertThat(testManyToOneBack.getTestCustomTableName()).isNull();

        testCustomTableName.testManyToOnes(new HashSet<>(Set.of(testManyToOneBack)));
        assertThat(testCustomTableName.getTestManyToOnes()).containsOnly(testManyToOneBack);
        assertThat(testManyToOneBack.getTestCustomTableName()).isEqualTo(testCustomTableName);

        testCustomTableName.setTestManyToOnes(new HashSet<>());
        assertThat(testCustomTableName.getTestManyToOnes()).doesNotContain(testManyToOneBack);
        assertThat(testManyToOneBack.getTestCustomTableName()).isNull();
    }

    @Test
    void testManyToManyTest() {
        TestCustomTableName testCustomTableName = getTestCustomTableNameRandomSampleGenerator();
        TestManyToMany testManyToManyBack = getTestManyToManyRandomSampleGenerator();

        testCustomTableName.addTestManyToMany(testManyToManyBack);
        assertThat(testCustomTableName.getTestManyToManies()).containsOnly(testManyToManyBack);
        assertThat(testManyToManyBack.getTestCustomTableNames()).containsOnly(testCustomTableName);

        testCustomTableName.removeTestManyToMany(testManyToManyBack);
        assertThat(testCustomTableName.getTestManyToManies()).doesNotContain(testManyToManyBack);
        assertThat(testManyToManyBack.getTestCustomTableNames()).doesNotContain(testCustomTableName);

        testCustomTableName.testManyToManies(new HashSet<>(Set.of(testManyToManyBack)));
        assertThat(testCustomTableName.getTestManyToManies()).containsOnly(testManyToManyBack);
        assertThat(testManyToManyBack.getTestCustomTableNames()).containsOnly(testCustomTableName);

        testCustomTableName.setTestManyToManies(new HashSet<>());
        assertThat(testCustomTableName.getTestManyToManies()).doesNotContain(testManyToManyBack);
        assertThat(testManyToManyBack.getTestCustomTableNames()).doesNotContain(testCustomTableName);
    }

    @Test
    void testOneToOneTest() {
        TestCustomTableName testCustomTableName = getTestCustomTableNameRandomSampleGenerator();
        TestOneToOne testOneToOneBack = getTestOneToOneRandomSampleGenerator();

        testCustomTableName.setTestOneToOne(testOneToOneBack);
        assertThat(testCustomTableName.getTestOneToOne()).isEqualTo(testOneToOneBack);
        assertThat(testOneToOneBack.getTestCustomTableName()).isEqualTo(testCustomTableName);

        testCustomTableName.testOneToOne(null);
        assertThat(testCustomTableName.getTestOneToOne()).isNull();
        assertThat(testOneToOneBack.getTestCustomTableName()).isNull();
    }

    @Test
    void testEntityTest() {
        TestCustomTableName testCustomTableName = getTestCustomTableNameRandomSampleGenerator();
        TestEntity testEntityBack = getTestEntityRandomSampleGenerator();

        testCustomTableName.setTestEntity(testEntityBack);
        assertThat(testCustomTableName.getTestEntity()).isEqualTo(testEntityBack);

        testCustomTableName.testEntity(null);
        assertThat(testCustomTableName.getTestEntity()).isNull();
    }

    @Test
    void superMegaLargeTestEntityTest() {
        TestCustomTableName testCustomTableName = getTestCustomTableNameRandomSampleGenerator();
        SuperMegaLargeTestEntity superMegaLargeTestEntityBack = getSuperMegaLargeTestEntityRandomSampleGenerator();

        testCustomTableName.setSuperMegaLargeTestEntity(superMegaLargeTestEntityBack);
        assertThat(testCustomTableName.getSuperMegaLargeTestEntity()).isEqualTo(superMegaLargeTestEntityBack);

        testCustomTableName.superMegaLargeTestEntity(null);
        assertThat(testCustomTableName.getSuperMegaLargeTestEntity()).isNull();
    }
}
