package com.mycompany.myapp.domain;

import static com.mycompany.myapp.domain.SuperMegaLargeTestEntityTestSamples.*;
import static com.mycompany.myapp.domain.TestCustomTableNameTestSamples.*;
import static com.mycompany.myapp.domain.TestEntityTestSamples.*;
import static com.mycompany.myapp.domain.TestInfiniteScrollTestSamples.*;
import static com.mycompany.myapp.domain.TestManyToOneTestSamples.*;
import static com.mycompany.myapp.domain.TestPaginationTestSamples.*;
import static com.mycompany.myapp.domain.TestServiceClassTestSamples.*;
import static com.mycompany.myapp.domain.TestServiceImplTestSamples.*;
import static org.assertj.core.api.Assertions.assertThat;

import com.mycompany.myapp.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class TestManyToOneTest {

    @Test
    void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(TestManyToOne.class);
        TestManyToOne testManyToOne1 = getTestManyToOneSample1();
        TestManyToOne testManyToOne2 = new TestManyToOne();
        assertThat(testManyToOne1).isNotEqualTo(testManyToOne2);

        testManyToOne2.setId(testManyToOne1.getId());
        assertThat(testManyToOne1).isEqualTo(testManyToOne2);

        testManyToOne2 = getTestManyToOneSample2();
        assertThat(testManyToOne1).isNotEqualTo(testManyToOne2);
    }

    @Test
    void testEntityTest() {
        TestManyToOne testManyToOne = getTestManyToOneRandomSampleGenerator();
        TestEntity testEntityBack = getTestEntityRandomSampleGenerator();

        testManyToOne.setTestEntity(testEntityBack);
        assertThat(testManyToOne.getTestEntity()).isEqualTo(testEntityBack);

        testManyToOne.testEntity(null);
        assertThat(testManyToOne.getTestEntity()).isNull();
    }

    @Test
    void testServiceClassTest() {
        TestManyToOne testManyToOne = getTestManyToOneRandomSampleGenerator();
        TestServiceClass testServiceClassBack = getTestServiceClassRandomSampleGenerator();

        testManyToOne.setTestServiceClass(testServiceClassBack);
        assertThat(testManyToOne.getTestServiceClass()).isEqualTo(testServiceClassBack);

        testManyToOne.testServiceClass(null);
        assertThat(testManyToOne.getTestServiceClass()).isNull();
    }

    @Test
    void testServiceImplTest() {
        TestManyToOne testManyToOne = getTestManyToOneRandomSampleGenerator();
        TestServiceImpl testServiceImplBack = getTestServiceImplRandomSampleGenerator();

        testManyToOne.setTestServiceImpl(testServiceImplBack);
        assertThat(testManyToOne.getTestServiceImpl()).isEqualTo(testServiceImplBack);

        testManyToOne.testServiceImpl(null);
        assertThat(testManyToOne.getTestServiceImpl()).isNull();
    }

    @Test
    void testInfiniteScrollTest() {
        TestManyToOne testManyToOne = getTestManyToOneRandomSampleGenerator();
        TestInfiniteScroll testInfiniteScrollBack = getTestInfiniteScrollRandomSampleGenerator();

        testManyToOne.setTestInfiniteScroll(testInfiniteScrollBack);
        assertThat(testManyToOne.getTestInfiniteScroll()).isEqualTo(testInfiniteScrollBack);

        testManyToOne.testInfiniteScroll(null);
        assertThat(testManyToOne.getTestInfiniteScroll()).isNull();
    }

    @Test
    void testPaginationTest() {
        TestManyToOne testManyToOne = getTestManyToOneRandomSampleGenerator();
        TestPagination testPaginationBack = getTestPaginationRandomSampleGenerator();

        testManyToOne.setTestPagination(testPaginationBack);
        assertThat(testManyToOne.getTestPagination()).isEqualTo(testPaginationBack);

        testManyToOne.testPagination(null);
        assertThat(testManyToOne.getTestPagination()).isNull();
    }

    @Test
    void testCustomTableNameTest() {
        TestManyToOne testManyToOne = getTestManyToOneRandomSampleGenerator();
        TestCustomTableName testCustomTableNameBack = getTestCustomTableNameRandomSampleGenerator();

        testManyToOne.setTestCustomTableName(testCustomTableNameBack);
        assertThat(testManyToOne.getTestCustomTableName()).isEqualTo(testCustomTableNameBack);

        testManyToOne.testCustomTableName(null);
        assertThat(testManyToOne.getTestCustomTableName()).isNull();
    }

    @Test
    void superMegaLargeTestEntityTest() {
        TestManyToOne testManyToOne = getTestManyToOneRandomSampleGenerator();
        SuperMegaLargeTestEntity superMegaLargeTestEntityBack = getSuperMegaLargeTestEntityRandomSampleGenerator();

        testManyToOne.setSuperMegaLargeTestEntity(superMegaLargeTestEntityBack);
        assertThat(testManyToOne.getSuperMegaLargeTestEntity()).isEqualTo(superMegaLargeTestEntityBack);

        testManyToOne.superMegaLargeTestEntity(null);
        assertThat(testManyToOne.getSuperMegaLargeTestEntity()).isNull();
    }
}
