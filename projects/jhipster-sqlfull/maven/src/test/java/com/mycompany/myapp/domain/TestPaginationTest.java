package com.mycompany.myapp.domain;

import static com.mycompany.myapp.domain.TestManyToManyTestSamples.*;
import static com.mycompany.myapp.domain.TestManyToOneTestSamples.*;
import static com.mycompany.myapp.domain.TestOneToOneTestSamples.*;
import static com.mycompany.myapp.domain.TestPaginationTestSamples.*;
import static org.assertj.core.api.Assertions.assertThat;

import com.mycompany.myapp.web.rest.TestUtil;
import java.util.HashSet;
import java.util.Set;
import org.junit.jupiter.api.Test;

class TestPaginationTest {

    @Test
    void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(TestPagination.class);
        TestPagination testPagination1 = getTestPaginationSample1();
        TestPagination testPagination2 = new TestPagination();
        assertThat(testPagination1).isNotEqualTo(testPagination2);

        testPagination2.setId(testPagination1.getId());
        assertThat(testPagination1).isEqualTo(testPagination2);

        testPagination2 = getTestPaginationSample2();
        assertThat(testPagination1).isNotEqualTo(testPagination2);
    }

    @Test
    void testManyToOneTest() {
        TestPagination testPagination = getTestPaginationRandomSampleGenerator();
        TestManyToOne testManyToOneBack = getTestManyToOneRandomSampleGenerator();

        testPagination.addTestManyToOne(testManyToOneBack);
        assertThat(testPagination.getTestManyToOnes()).containsOnly(testManyToOneBack);
        assertThat(testManyToOneBack.getTestPagination()).isEqualTo(testPagination);

        testPagination.removeTestManyToOne(testManyToOneBack);
        assertThat(testPagination.getTestManyToOnes()).doesNotContain(testManyToOneBack);
        assertThat(testManyToOneBack.getTestPagination()).isNull();

        testPagination.testManyToOnes(new HashSet<>(Set.of(testManyToOneBack)));
        assertThat(testPagination.getTestManyToOnes()).containsOnly(testManyToOneBack);
        assertThat(testManyToOneBack.getTestPagination()).isEqualTo(testPagination);

        testPagination.setTestManyToOnes(new HashSet<>());
        assertThat(testPagination.getTestManyToOnes()).doesNotContain(testManyToOneBack);
        assertThat(testManyToOneBack.getTestPagination()).isNull();
    }

    @Test
    void testManyToManyTest() {
        TestPagination testPagination = getTestPaginationRandomSampleGenerator();
        TestManyToMany testManyToManyBack = getTestManyToManyRandomSampleGenerator();

        testPagination.addTestManyToMany(testManyToManyBack);
        assertThat(testPagination.getTestManyToManies()).containsOnly(testManyToManyBack);
        assertThat(testManyToManyBack.getTestPaginations()).containsOnly(testPagination);

        testPagination.removeTestManyToMany(testManyToManyBack);
        assertThat(testPagination.getTestManyToManies()).doesNotContain(testManyToManyBack);
        assertThat(testManyToManyBack.getTestPaginations()).doesNotContain(testPagination);

        testPagination.testManyToManies(new HashSet<>(Set.of(testManyToManyBack)));
        assertThat(testPagination.getTestManyToManies()).containsOnly(testManyToManyBack);
        assertThat(testManyToManyBack.getTestPaginations()).containsOnly(testPagination);

        testPagination.setTestManyToManies(new HashSet<>());
        assertThat(testPagination.getTestManyToManies()).doesNotContain(testManyToManyBack);
        assertThat(testManyToManyBack.getTestPaginations()).doesNotContain(testPagination);
    }

    @Test
    void testOneToOneTest() {
        TestPagination testPagination = getTestPaginationRandomSampleGenerator();
        TestOneToOne testOneToOneBack = getTestOneToOneRandomSampleGenerator();

        testPagination.setTestOneToOne(testOneToOneBack);
        assertThat(testPagination.getTestOneToOne()).isEqualTo(testOneToOneBack);
        assertThat(testOneToOneBack.getTestPagination()).isEqualTo(testPagination);

        testPagination.testOneToOne(null);
        assertThat(testPagination.getTestOneToOne()).isNull();
        assertThat(testOneToOneBack.getTestPagination()).isNull();
    }
}
