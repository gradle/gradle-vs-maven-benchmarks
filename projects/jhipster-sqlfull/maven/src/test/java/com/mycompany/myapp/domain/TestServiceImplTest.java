package com.mycompany.myapp.domain;

import static com.mycompany.myapp.domain.TestManyToManyTestSamples.*;
import static com.mycompany.myapp.domain.TestManyToOneTestSamples.*;
import static com.mycompany.myapp.domain.TestOneToOneTestSamples.*;
import static com.mycompany.myapp.domain.TestServiceImplTestSamples.*;
import static org.assertj.core.api.Assertions.assertThat;

import com.mycompany.myapp.web.rest.TestUtil;
import java.util.HashSet;
import java.util.Set;
import org.junit.jupiter.api.Test;

class TestServiceImplTest {

    @Test
    void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(TestServiceImpl.class);
        TestServiceImpl testServiceImpl1 = getTestServiceImplSample1();
        TestServiceImpl testServiceImpl2 = new TestServiceImpl();
        assertThat(testServiceImpl1).isNotEqualTo(testServiceImpl2);

        testServiceImpl2.setId(testServiceImpl1.getId());
        assertThat(testServiceImpl1).isEqualTo(testServiceImpl2);

        testServiceImpl2 = getTestServiceImplSample2();
        assertThat(testServiceImpl1).isNotEqualTo(testServiceImpl2);
    }

    @Test
    void testManyToOneTest() {
        TestServiceImpl testServiceImpl = getTestServiceImplRandomSampleGenerator();
        TestManyToOne testManyToOneBack = getTestManyToOneRandomSampleGenerator();

        testServiceImpl.addTestManyToOne(testManyToOneBack);
        assertThat(testServiceImpl.getTestManyToOnes()).containsOnly(testManyToOneBack);
        assertThat(testManyToOneBack.getTestServiceImpl()).isEqualTo(testServiceImpl);

        testServiceImpl.removeTestManyToOne(testManyToOneBack);
        assertThat(testServiceImpl.getTestManyToOnes()).doesNotContain(testManyToOneBack);
        assertThat(testManyToOneBack.getTestServiceImpl()).isNull();

        testServiceImpl.testManyToOnes(new HashSet<>(Set.of(testManyToOneBack)));
        assertThat(testServiceImpl.getTestManyToOnes()).containsOnly(testManyToOneBack);
        assertThat(testManyToOneBack.getTestServiceImpl()).isEqualTo(testServiceImpl);

        testServiceImpl.setTestManyToOnes(new HashSet<>());
        assertThat(testServiceImpl.getTestManyToOnes()).doesNotContain(testManyToOneBack);
        assertThat(testManyToOneBack.getTestServiceImpl()).isNull();
    }

    @Test
    void testManyToManyTest() {
        TestServiceImpl testServiceImpl = getTestServiceImplRandomSampleGenerator();
        TestManyToMany testManyToManyBack = getTestManyToManyRandomSampleGenerator();

        testServiceImpl.addTestManyToMany(testManyToManyBack);
        assertThat(testServiceImpl.getTestManyToManies()).containsOnly(testManyToManyBack);
        assertThat(testManyToManyBack.getTestServiceImpls()).containsOnly(testServiceImpl);

        testServiceImpl.removeTestManyToMany(testManyToManyBack);
        assertThat(testServiceImpl.getTestManyToManies()).doesNotContain(testManyToManyBack);
        assertThat(testManyToManyBack.getTestServiceImpls()).doesNotContain(testServiceImpl);

        testServiceImpl.testManyToManies(new HashSet<>(Set.of(testManyToManyBack)));
        assertThat(testServiceImpl.getTestManyToManies()).containsOnly(testManyToManyBack);
        assertThat(testManyToManyBack.getTestServiceImpls()).containsOnly(testServiceImpl);

        testServiceImpl.setTestManyToManies(new HashSet<>());
        assertThat(testServiceImpl.getTestManyToManies()).doesNotContain(testManyToManyBack);
        assertThat(testManyToManyBack.getTestServiceImpls()).doesNotContain(testServiceImpl);
    }

    @Test
    void testOneToOneTest() {
        TestServiceImpl testServiceImpl = getTestServiceImplRandomSampleGenerator();
        TestOneToOne testOneToOneBack = getTestOneToOneRandomSampleGenerator();

        testServiceImpl.setTestOneToOne(testOneToOneBack);
        assertThat(testServiceImpl.getTestOneToOne()).isEqualTo(testOneToOneBack);
        assertThat(testOneToOneBack.getTestServiceImpl()).isEqualTo(testServiceImpl);

        testServiceImpl.testOneToOne(null);
        assertThat(testServiceImpl.getTestOneToOne()).isNull();
        assertThat(testOneToOneBack.getTestServiceImpl()).isNull();
    }
}
