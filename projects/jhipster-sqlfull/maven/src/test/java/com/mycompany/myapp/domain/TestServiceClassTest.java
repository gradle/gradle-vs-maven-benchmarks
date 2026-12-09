package com.mycompany.myapp.domain;

import static com.mycompany.myapp.domain.TestManyToManyTestSamples.*;
import static com.mycompany.myapp.domain.TestManyToOneTestSamples.*;
import static com.mycompany.myapp.domain.TestOneToOneTestSamples.*;
import static com.mycompany.myapp.domain.TestServiceClassTestSamples.*;
import static org.assertj.core.api.Assertions.assertThat;

import com.mycompany.myapp.web.rest.TestUtil;
import java.util.HashSet;
import java.util.Set;
import org.junit.jupiter.api.Test;

class TestServiceClassTest {

    @Test
    void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(TestServiceClass.class);
        TestServiceClass testServiceClass1 = getTestServiceClassSample1();
        TestServiceClass testServiceClass2 = new TestServiceClass();
        assertThat(testServiceClass1).isNotEqualTo(testServiceClass2);

        testServiceClass2.setId(testServiceClass1.getId());
        assertThat(testServiceClass1).isEqualTo(testServiceClass2);

        testServiceClass2 = getTestServiceClassSample2();
        assertThat(testServiceClass1).isNotEqualTo(testServiceClass2);
    }

    @Test
    void testManyToOneTest() {
        TestServiceClass testServiceClass = getTestServiceClassRandomSampleGenerator();
        TestManyToOne testManyToOneBack = getTestManyToOneRandomSampleGenerator();

        testServiceClass.addTestManyToOne(testManyToOneBack);
        assertThat(testServiceClass.getTestManyToOnes()).containsOnly(testManyToOneBack);
        assertThat(testManyToOneBack.getTestServiceClass()).isEqualTo(testServiceClass);

        testServiceClass.removeTestManyToOne(testManyToOneBack);
        assertThat(testServiceClass.getTestManyToOnes()).doesNotContain(testManyToOneBack);
        assertThat(testManyToOneBack.getTestServiceClass()).isNull();

        testServiceClass.testManyToOnes(new HashSet<>(Set.of(testManyToOneBack)));
        assertThat(testServiceClass.getTestManyToOnes()).containsOnly(testManyToOneBack);
        assertThat(testManyToOneBack.getTestServiceClass()).isEqualTo(testServiceClass);

        testServiceClass.setTestManyToOnes(new HashSet<>());
        assertThat(testServiceClass.getTestManyToOnes()).doesNotContain(testManyToOneBack);
        assertThat(testManyToOneBack.getTestServiceClass()).isNull();
    }

    @Test
    void testManyToManyTest() {
        TestServiceClass testServiceClass = getTestServiceClassRandomSampleGenerator();
        TestManyToMany testManyToManyBack = getTestManyToManyRandomSampleGenerator();

        testServiceClass.addTestManyToMany(testManyToManyBack);
        assertThat(testServiceClass.getTestManyToManies()).containsOnly(testManyToManyBack);
        assertThat(testManyToManyBack.getTestServiceClasses()).containsOnly(testServiceClass);

        testServiceClass.removeTestManyToMany(testManyToManyBack);
        assertThat(testServiceClass.getTestManyToManies()).doesNotContain(testManyToManyBack);
        assertThat(testManyToManyBack.getTestServiceClasses()).doesNotContain(testServiceClass);

        testServiceClass.testManyToManies(new HashSet<>(Set.of(testManyToManyBack)));
        assertThat(testServiceClass.getTestManyToManies()).containsOnly(testManyToManyBack);
        assertThat(testManyToManyBack.getTestServiceClasses()).containsOnly(testServiceClass);

        testServiceClass.setTestManyToManies(new HashSet<>());
        assertThat(testServiceClass.getTestManyToManies()).doesNotContain(testManyToManyBack);
        assertThat(testManyToManyBack.getTestServiceClasses()).doesNotContain(testServiceClass);
    }

    @Test
    void testOneToOneTest() {
        TestServiceClass testServiceClass = getTestServiceClassRandomSampleGenerator();
        TestOneToOne testOneToOneBack = getTestOneToOneRandomSampleGenerator();

        testServiceClass.setTestOneToOne(testOneToOneBack);
        assertThat(testServiceClass.getTestOneToOne()).isEqualTo(testOneToOneBack);
        assertThat(testOneToOneBack.getTestServiceClass()).isEqualTo(testServiceClass);

        testServiceClass.testOneToOne(null);
        assertThat(testServiceClass.getTestOneToOne()).isNull();
        assertThat(testOneToOneBack.getTestServiceClass()).isNull();
    }
}
