package com.mycompany.myapp.domain;

import static com.mycompany.myapp.domain.SuperMegaLargeTestEntityTestSamples.*;
import static com.mycompany.myapp.domain.TestCustomTableNameTestSamples.*;
import static com.mycompany.myapp.domain.TestEntityTestSamples.*;
import static com.mycompany.myapp.domain.TestInfiniteScrollTestSamples.*;
import static com.mycompany.myapp.domain.TestManyToManyTestSamples.*;
import static com.mycompany.myapp.domain.TestPaginationTestSamples.*;
import static com.mycompany.myapp.domain.TestServiceClassTestSamples.*;
import static com.mycompany.myapp.domain.TestServiceImplTestSamples.*;
import static org.assertj.core.api.Assertions.assertThat;

import com.mycompany.myapp.web.rest.TestUtil;
import java.util.HashSet;
import java.util.Set;
import org.junit.jupiter.api.Test;

class TestManyToManyTest {

    @Test
    void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(TestManyToMany.class);
        TestManyToMany testManyToMany1 = getTestManyToManySample1();
        TestManyToMany testManyToMany2 = new TestManyToMany();
        assertThat(testManyToMany1).isNotEqualTo(testManyToMany2);

        testManyToMany2.setId(testManyToMany1.getId());
        assertThat(testManyToMany1).isEqualTo(testManyToMany2);

        testManyToMany2 = getTestManyToManySample2();
        assertThat(testManyToMany1).isNotEqualTo(testManyToMany2);
    }

    @Test
    void testEntityTest() {
        TestManyToMany testManyToMany = getTestManyToManyRandomSampleGenerator();
        TestEntity testEntityBack = getTestEntityRandomSampleGenerator();

        testManyToMany.addTestEntity(testEntityBack);
        assertThat(testManyToMany.getTestEntities()).containsOnly(testEntityBack);

        testManyToMany.removeTestEntity(testEntityBack);
        assertThat(testManyToMany.getTestEntities()).doesNotContain(testEntityBack);

        testManyToMany.testEntities(new HashSet<>(Set.of(testEntityBack)));
        assertThat(testManyToMany.getTestEntities()).containsOnly(testEntityBack);

        testManyToMany.setTestEntities(new HashSet<>());
        assertThat(testManyToMany.getTestEntities()).doesNotContain(testEntityBack);
    }

    @Test
    void testServiceClassTest() {
        TestManyToMany testManyToMany = getTestManyToManyRandomSampleGenerator();
        TestServiceClass testServiceClassBack = getTestServiceClassRandomSampleGenerator();

        testManyToMany.addTestServiceClass(testServiceClassBack);
        assertThat(testManyToMany.getTestServiceClasses()).containsOnly(testServiceClassBack);

        testManyToMany.removeTestServiceClass(testServiceClassBack);
        assertThat(testManyToMany.getTestServiceClasses()).doesNotContain(testServiceClassBack);

        testManyToMany.testServiceClasses(new HashSet<>(Set.of(testServiceClassBack)));
        assertThat(testManyToMany.getTestServiceClasses()).containsOnly(testServiceClassBack);

        testManyToMany.setTestServiceClasses(new HashSet<>());
        assertThat(testManyToMany.getTestServiceClasses()).doesNotContain(testServiceClassBack);
    }

    @Test
    void testServiceImplTest() {
        TestManyToMany testManyToMany = getTestManyToManyRandomSampleGenerator();
        TestServiceImpl testServiceImplBack = getTestServiceImplRandomSampleGenerator();

        testManyToMany.addTestServiceImpl(testServiceImplBack);
        assertThat(testManyToMany.getTestServiceImpls()).containsOnly(testServiceImplBack);

        testManyToMany.removeTestServiceImpl(testServiceImplBack);
        assertThat(testManyToMany.getTestServiceImpls()).doesNotContain(testServiceImplBack);

        testManyToMany.testServiceImpls(new HashSet<>(Set.of(testServiceImplBack)));
        assertThat(testManyToMany.getTestServiceImpls()).containsOnly(testServiceImplBack);

        testManyToMany.setTestServiceImpls(new HashSet<>());
        assertThat(testManyToMany.getTestServiceImpls()).doesNotContain(testServiceImplBack);
    }

    @Test
    void testInfiniteScrollTest() {
        TestManyToMany testManyToMany = getTestManyToManyRandomSampleGenerator();
        TestInfiniteScroll testInfiniteScrollBack = getTestInfiniteScrollRandomSampleGenerator();

        testManyToMany.addTestInfiniteScroll(testInfiniteScrollBack);
        assertThat(testManyToMany.getTestInfiniteScrolls()).containsOnly(testInfiniteScrollBack);

        testManyToMany.removeTestInfiniteScroll(testInfiniteScrollBack);
        assertThat(testManyToMany.getTestInfiniteScrolls()).doesNotContain(testInfiniteScrollBack);

        testManyToMany.testInfiniteScrolls(new HashSet<>(Set.of(testInfiniteScrollBack)));
        assertThat(testManyToMany.getTestInfiniteScrolls()).containsOnly(testInfiniteScrollBack);

        testManyToMany.setTestInfiniteScrolls(new HashSet<>());
        assertThat(testManyToMany.getTestInfiniteScrolls()).doesNotContain(testInfiniteScrollBack);
    }

    @Test
    void testPaginationTest() {
        TestManyToMany testManyToMany = getTestManyToManyRandomSampleGenerator();
        TestPagination testPaginationBack = getTestPaginationRandomSampleGenerator();

        testManyToMany.addTestPagination(testPaginationBack);
        assertThat(testManyToMany.getTestPaginations()).containsOnly(testPaginationBack);

        testManyToMany.removeTestPagination(testPaginationBack);
        assertThat(testManyToMany.getTestPaginations()).doesNotContain(testPaginationBack);

        testManyToMany.testPaginations(new HashSet<>(Set.of(testPaginationBack)));
        assertThat(testManyToMany.getTestPaginations()).containsOnly(testPaginationBack);

        testManyToMany.setTestPaginations(new HashSet<>());
        assertThat(testManyToMany.getTestPaginations()).doesNotContain(testPaginationBack);
    }

    @Test
    void testCustomTableNameTest() {
        TestManyToMany testManyToMany = getTestManyToManyRandomSampleGenerator();
        TestCustomTableName testCustomTableNameBack = getTestCustomTableNameRandomSampleGenerator();

        testManyToMany.addTestCustomTableName(testCustomTableNameBack);
        assertThat(testManyToMany.getTestCustomTableNames()).containsOnly(testCustomTableNameBack);

        testManyToMany.removeTestCustomTableName(testCustomTableNameBack);
        assertThat(testManyToMany.getTestCustomTableNames()).doesNotContain(testCustomTableNameBack);

        testManyToMany.testCustomTableNames(new HashSet<>(Set.of(testCustomTableNameBack)));
        assertThat(testManyToMany.getTestCustomTableNames()).containsOnly(testCustomTableNameBack);

        testManyToMany.setTestCustomTableNames(new HashSet<>());
        assertThat(testManyToMany.getTestCustomTableNames()).doesNotContain(testCustomTableNameBack);
    }

    @Test
    void superMegaLargeTestEntityTest() {
        TestManyToMany testManyToMany = getTestManyToManyRandomSampleGenerator();
        SuperMegaLargeTestEntity superMegaLargeTestEntityBack = getSuperMegaLargeTestEntityRandomSampleGenerator();

        testManyToMany.addSuperMegaLargeTestEntity(superMegaLargeTestEntityBack);
        assertThat(testManyToMany.getSuperMegaLargeTestEntities()).containsOnly(superMegaLargeTestEntityBack);

        testManyToMany.removeSuperMegaLargeTestEntity(superMegaLargeTestEntityBack);
        assertThat(testManyToMany.getSuperMegaLargeTestEntities()).doesNotContain(superMegaLargeTestEntityBack);

        testManyToMany.superMegaLargeTestEntities(new HashSet<>(Set.of(superMegaLargeTestEntityBack)));
        assertThat(testManyToMany.getSuperMegaLargeTestEntities()).containsOnly(superMegaLargeTestEntityBack);

        testManyToMany.setSuperMegaLargeTestEntities(new HashSet<>());
        assertThat(testManyToMany.getSuperMegaLargeTestEntities()).doesNotContain(superMegaLargeTestEntityBack);
    }
}
