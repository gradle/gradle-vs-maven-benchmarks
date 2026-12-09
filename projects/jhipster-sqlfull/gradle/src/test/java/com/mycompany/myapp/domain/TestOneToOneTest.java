package com.mycompany.myapp.domain;

import static com.mycompany.myapp.domain.SuperMegaLargeTestEntityTestSamples.*;
import static com.mycompany.myapp.domain.TestCustomTableNameTestSamples.*;
import static com.mycompany.myapp.domain.TestEntityTestSamples.*;
import static com.mycompany.myapp.domain.TestInfiniteScrollTestSamples.*;
import static com.mycompany.myapp.domain.TestOneToOneTestSamples.*;
import static com.mycompany.myapp.domain.TestPaginationTestSamples.*;
import static com.mycompany.myapp.domain.TestServiceClassTestSamples.*;
import static com.mycompany.myapp.domain.TestServiceImplTestSamples.*;
import static org.assertj.core.api.Assertions.assertThat;

import com.mycompany.myapp.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class TestOneToOneTest {

    @Test
    void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(TestOneToOne.class);
        TestOneToOne testOneToOne1 = getTestOneToOneSample1();
        TestOneToOne testOneToOne2 = new TestOneToOne();
        assertThat(testOneToOne1).isNotEqualTo(testOneToOne2);

        testOneToOne2.setId(testOneToOne1.getId());
        assertThat(testOneToOne1).isEqualTo(testOneToOne2);

        testOneToOne2 = getTestOneToOneSample2();
        assertThat(testOneToOne1).isNotEqualTo(testOneToOne2);
    }

    @Test
    void testEntityTest() {
        TestOneToOne testOneToOne = getTestOneToOneRandomSampleGenerator();
        TestEntity testEntityBack = getTestEntityRandomSampleGenerator();

        testOneToOne.setTestEntity(testEntityBack);
        assertThat(testOneToOne.getTestEntity()).isEqualTo(testEntityBack);

        testOneToOne.testEntity(null);
        assertThat(testOneToOne.getTestEntity()).isNull();
    }

    @Test
    void testServiceClassTest() {
        TestOneToOne testOneToOne = getTestOneToOneRandomSampleGenerator();
        TestServiceClass testServiceClassBack = getTestServiceClassRandomSampleGenerator();

        testOneToOne.setTestServiceClass(testServiceClassBack);
        assertThat(testOneToOne.getTestServiceClass()).isEqualTo(testServiceClassBack);

        testOneToOne.testServiceClass(null);
        assertThat(testOneToOne.getTestServiceClass()).isNull();
    }

    @Test
    void testServiceImplTest() {
        TestOneToOne testOneToOne = getTestOneToOneRandomSampleGenerator();
        TestServiceImpl testServiceImplBack = getTestServiceImplRandomSampleGenerator();

        testOneToOne.setTestServiceImpl(testServiceImplBack);
        assertThat(testOneToOne.getTestServiceImpl()).isEqualTo(testServiceImplBack);

        testOneToOne.testServiceImpl(null);
        assertThat(testOneToOne.getTestServiceImpl()).isNull();
    }

    @Test
    void testInfiniteScrollTest() {
        TestOneToOne testOneToOne = getTestOneToOneRandomSampleGenerator();
        TestInfiniteScroll testInfiniteScrollBack = getTestInfiniteScrollRandomSampleGenerator();

        testOneToOne.setTestInfiniteScroll(testInfiniteScrollBack);
        assertThat(testOneToOne.getTestInfiniteScroll()).isEqualTo(testInfiniteScrollBack);

        testOneToOne.testInfiniteScroll(null);
        assertThat(testOneToOne.getTestInfiniteScroll()).isNull();
    }

    @Test
    void testPaginationTest() {
        TestOneToOne testOneToOne = getTestOneToOneRandomSampleGenerator();
        TestPagination testPaginationBack = getTestPaginationRandomSampleGenerator();

        testOneToOne.setTestPagination(testPaginationBack);
        assertThat(testOneToOne.getTestPagination()).isEqualTo(testPaginationBack);

        testOneToOne.testPagination(null);
        assertThat(testOneToOne.getTestPagination()).isNull();
    }

    @Test
    void testCustomTableNameTest() {
        TestOneToOne testOneToOne = getTestOneToOneRandomSampleGenerator();
        TestCustomTableName testCustomTableNameBack = getTestCustomTableNameRandomSampleGenerator();

        testOneToOne.setTestCustomTableName(testCustomTableNameBack);
        assertThat(testOneToOne.getTestCustomTableName()).isEqualTo(testCustomTableNameBack);

        testOneToOne.testCustomTableName(null);
        assertThat(testOneToOne.getTestCustomTableName()).isNull();
    }

    @Test
    void superMegaLargeTestEntityTest() {
        TestOneToOne testOneToOne = getTestOneToOneRandomSampleGenerator();
        SuperMegaLargeTestEntity superMegaLargeTestEntityBack = getSuperMegaLargeTestEntityRandomSampleGenerator();

        testOneToOne.setSuperMegaLargeTestEntity(superMegaLargeTestEntityBack);
        assertThat(testOneToOne.getSuperMegaLargeTestEntity()).isEqualTo(superMegaLargeTestEntityBack);

        testOneToOne.superMegaLargeTestEntity(null);
        assertThat(testOneToOne.getSuperMegaLargeTestEntity()).isNull();
    }
}
