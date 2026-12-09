package com.mycompany.myapp.domain;

import static com.mycompany.myapp.domain.TestInfiniteScrollTestSamples.*;
import static com.mycompany.myapp.domain.TestManyToManyTestSamples.*;
import static com.mycompany.myapp.domain.TestManyToOneTestSamples.*;
import static com.mycompany.myapp.domain.TestOneToOneTestSamples.*;
import static org.assertj.core.api.Assertions.assertThat;

import com.mycompany.myapp.web.rest.TestUtil;
import java.util.HashSet;
import java.util.Set;
import org.junit.jupiter.api.Test;

class TestInfiniteScrollTest {

    @Test
    void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(TestInfiniteScroll.class);
        TestInfiniteScroll testInfiniteScroll1 = getTestInfiniteScrollSample1();
        TestInfiniteScroll testInfiniteScroll2 = new TestInfiniteScroll();
        assertThat(testInfiniteScroll1).isNotEqualTo(testInfiniteScroll2);

        testInfiniteScroll2.setId(testInfiniteScroll1.getId());
        assertThat(testInfiniteScroll1).isEqualTo(testInfiniteScroll2);

        testInfiniteScroll2 = getTestInfiniteScrollSample2();
        assertThat(testInfiniteScroll1).isNotEqualTo(testInfiniteScroll2);
    }

    @Test
    void testManyToOneTest() {
        TestInfiniteScroll testInfiniteScroll = getTestInfiniteScrollRandomSampleGenerator();
        TestManyToOne testManyToOneBack = getTestManyToOneRandomSampleGenerator();

        testInfiniteScroll.addTestManyToOne(testManyToOneBack);
        assertThat(testInfiniteScroll.getTestManyToOnes()).containsOnly(testManyToOneBack);
        assertThat(testManyToOneBack.getTestInfiniteScroll()).isEqualTo(testInfiniteScroll);

        testInfiniteScroll.removeTestManyToOne(testManyToOneBack);
        assertThat(testInfiniteScroll.getTestManyToOnes()).doesNotContain(testManyToOneBack);
        assertThat(testManyToOneBack.getTestInfiniteScroll()).isNull();

        testInfiniteScroll.testManyToOnes(new HashSet<>(Set.of(testManyToOneBack)));
        assertThat(testInfiniteScroll.getTestManyToOnes()).containsOnly(testManyToOneBack);
        assertThat(testManyToOneBack.getTestInfiniteScroll()).isEqualTo(testInfiniteScroll);

        testInfiniteScroll.setTestManyToOnes(new HashSet<>());
        assertThat(testInfiniteScroll.getTestManyToOnes()).doesNotContain(testManyToOneBack);
        assertThat(testManyToOneBack.getTestInfiniteScroll()).isNull();
    }

    @Test
    void testManyToManyTest() {
        TestInfiniteScroll testInfiniteScroll = getTestInfiniteScrollRandomSampleGenerator();
        TestManyToMany testManyToManyBack = getTestManyToManyRandomSampleGenerator();

        testInfiniteScroll.addTestManyToMany(testManyToManyBack);
        assertThat(testInfiniteScroll.getTestManyToManies()).containsOnly(testManyToManyBack);
        assertThat(testManyToManyBack.getTestInfiniteScrolls()).containsOnly(testInfiniteScroll);

        testInfiniteScroll.removeTestManyToMany(testManyToManyBack);
        assertThat(testInfiniteScroll.getTestManyToManies()).doesNotContain(testManyToManyBack);
        assertThat(testManyToManyBack.getTestInfiniteScrolls()).doesNotContain(testInfiniteScroll);

        testInfiniteScroll.testManyToManies(new HashSet<>(Set.of(testManyToManyBack)));
        assertThat(testInfiniteScroll.getTestManyToManies()).containsOnly(testManyToManyBack);
        assertThat(testManyToManyBack.getTestInfiniteScrolls()).containsOnly(testInfiniteScroll);

        testInfiniteScroll.setTestManyToManies(new HashSet<>());
        assertThat(testInfiniteScroll.getTestManyToManies()).doesNotContain(testManyToManyBack);
        assertThat(testManyToManyBack.getTestInfiniteScrolls()).doesNotContain(testInfiniteScroll);
    }

    @Test
    void testOneToOneTest() {
        TestInfiniteScroll testInfiniteScroll = getTestInfiniteScrollRandomSampleGenerator();
        TestOneToOne testOneToOneBack = getTestOneToOneRandomSampleGenerator();

        testInfiniteScroll.setTestOneToOne(testOneToOneBack);
        assertThat(testInfiniteScroll.getTestOneToOne()).isEqualTo(testOneToOneBack);
        assertThat(testOneToOneBack.getTestInfiniteScroll()).isEqualTo(testInfiniteScroll);

        testInfiniteScroll.testOneToOne(null);
        assertThat(testInfiniteScroll.getTestOneToOne()).isNull();
        assertThat(testOneToOneBack.getTestInfiniteScroll()).isNull();
    }
}
