package com.mycompany.myapp.domain;

import static com.mycompany.myapp.domain.TestManyRelPaginDTOTestSamples.*;
import static com.mycompany.myapp.domain.TestMapstructTestSamples.*;
import static org.assertj.core.api.Assertions.assertThat;

import com.mycompany.myapp.web.rest.TestUtil;
import java.util.HashSet;
import java.util.Set;
import org.junit.jupiter.api.Test;

class TestMapstructTest {

    @Test
    void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(TestMapstruct.class);
        TestMapstruct testMapstruct1 = getTestMapstructSample1();
        TestMapstruct testMapstruct2 = new TestMapstruct();
        assertThat(testMapstruct1).isNotEqualTo(testMapstruct2);

        testMapstruct2.setId(testMapstruct1.getId());
        assertThat(testMapstruct1).isEqualTo(testMapstruct2);

        testMapstruct2 = getTestMapstructSample2();
        assertThat(testMapstruct1).isNotEqualTo(testMapstruct2);
    }

    @Test
    void testMapstructOwnerOneToOneTest() {
        TestMapstruct testMapstruct = getTestMapstructRandomSampleGenerator();
        TestManyRelPaginDTO testManyRelPaginDTOBack = getTestManyRelPaginDTORandomSampleGenerator();

        testMapstruct.setTestMapstructOwnerOneToOne(testManyRelPaginDTOBack);
        assertThat(testMapstruct.getTestMapstructOwnerOneToOne()).isEqualTo(testManyRelPaginDTOBack);

        testMapstruct.testMapstructOwnerOneToOne(null);
        assertThat(testMapstruct.getTestMapstructOwnerOneToOne()).isNull();
    }

    @Test
    void testMapstructOwnerManyToManyTest() {
        TestMapstruct testMapstruct = getTestMapstructRandomSampleGenerator();
        TestManyRelPaginDTO testManyRelPaginDTOBack = getTestManyRelPaginDTORandomSampleGenerator();

        testMapstruct.addTestMapstructOwnerManyToMany(testManyRelPaginDTOBack);
        assertThat(testMapstruct.getTestMapstructOwnerManyToManies()).containsOnly(testManyRelPaginDTOBack);

        testMapstruct.removeTestMapstructOwnerManyToMany(testManyRelPaginDTOBack);
        assertThat(testMapstruct.getTestMapstructOwnerManyToManies()).doesNotContain(testManyRelPaginDTOBack);

        testMapstruct.testMapstructOwnerManyToManies(new HashSet<>(Set.of(testManyRelPaginDTOBack)));
        assertThat(testMapstruct.getTestMapstructOwnerManyToManies()).containsOnly(testManyRelPaginDTOBack);

        testMapstruct.setTestMapstructOwnerManyToManies(new HashSet<>());
        assertThat(testMapstruct.getTestMapstructOwnerManyToManies()).doesNotContain(testManyRelPaginDTOBack);
    }

    @Test
    void testMapstructOwnerManyToOneTest() {
        TestMapstruct testMapstruct = getTestMapstructRandomSampleGenerator();
        TestManyRelPaginDTO testManyRelPaginDTOBack = getTestManyRelPaginDTORandomSampleGenerator();

        testMapstruct.setTestMapstructOwnerManyToOne(testManyRelPaginDTOBack);
        assertThat(testMapstruct.getTestMapstructOwnerManyToOne()).isEqualTo(testManyRelPaginDTOBack);

        testMapstruct.testMapstructOwnerManyToOne(null);
        assertThat(testMapstruct.getTestMapstructOwnerManyToOne()).isNull();
    }

    @Test
    void testMapstructBackOneToOneTest() {
        TestMapstruct testMapstruct = getTestMapstructRandomSampleGenerator();
        TestManyRelPaginDTO testManyRelPaginDTOBack = getTestManyRelPaginDTORandomSampleGenerator();

        testMapstruct.setTestMapstructBackOneToOne(testManyRelPaginDTOBack);
        assertThat(testMapstruct.getTestMapstructBackOneToOne()).isEqualTo(testManyRelPaginDTOBack);
        assertThat(testManyRelPaginDTOBack.getBackTestMapstructBackOneToOne()).isEqualTo(testMapstruct);

        testMapstruct.testMapstructBackOneToOne(null);
        assertThat(testMapstruct.getTestMapstructBackOneToOne()).isNull();
        assertThat(testManyRelPaginDTOBack.getBackTestMapstructBackOneToOne()).isNull();
    }

    @Test
    void testMapstructBackManyToManyTest() {
        TestMapstruct testMapstruct = getTestMapstructRandomSampleGenerator();
        TestManyRelPaginDTO testManyRelPaginDTOBack = getTestManyRelPaginDTORandomSampleGenerator();

        testMapstruct.addTestMapstructBackManyToMany(testManyRelPaginDTOBack);
        assertThat(testMapstruct.getTestMapstructBackManyToManies()).containsOnly(testManyRelPaginDTOBack);
        assertThat(testManyRelPaginDTOBack.getBackTestMapstructBackManyToManies()).containsOnly(testMapstruct);

        testMapstruct.removeTestMapstructBackManyToMany(testManyRelPaginDTOBack);
        assertThat(testMapstruct.getTestMapstructBackManyToManies()).doesNotContain(testManyRelPaginDTOBack);
        assertThat(testManyRelPaginDTOBack.getBackTestMapstructBackManyToManies()).doesNotContain(testMapstruct);

        testMapstruct.testMapstructBackManyToManies(new HashSet<>(Set.of(testManyRelPaginDTOBack)));
        assertThat(testMapstruct.getTestMapstructBackManyToManies()).containsOnly(testManyRelPaginDTOBack);
        assertThat(testManyRelPaginDTOBack.getBackTestMapstructBackManyToManies()).containsOnly(testMapstruct);

        testMapstruct.setTestMapstructBackManyToManies(new HashSet<>());
        assertThat(testMapstruct.getTestMapstructBackManyToManies()).doesNotContain(testManyRelPaginDTOBack);
        assertThat(testManyRelPaginDTOBack.getBackTestMapstructBackManyToManies()).doesNotContain(testMapstruct);
    }

    @Test
    void testMapstructBackManyToOneTest() {
        TestMapstruct testMapstruct = getTestMapstructRandomSampleGenerator();
        TestManyRelPaginDTO testManyRelPaginDTOBack = getTestManyRelPaginDTORandomSampleGenerator();

        testMapstruct.addTestMapstructBackManyToOne(testManyRelPaginDTOBack);
        assertThat(testMapstruct.getTestMapstructBackManyToOnes()).containsOnly(testManyRelPaginDTOBack);
        assertThat(testManyRelPaginDTOBack.getBackTestMapstructBackManyToOne()).isEqualTo(testMapstruct);

        testMapstruct.removeTestMapstructBackManyToOne(testManyRelPaginDTOBack);
        assertThat(testMapstruct.getTestMapstructBackManyToOnes()).doesNotContain(testManyRelPaginDTOBack);
        assertThat(testManyRelPaginDTOBack.getBackTestMapstructBackManyToOne()).isNull();

        testMapstruct.testMapstructBackManyToOnes(new HashSet<>(Set.of(testManyRelPaginDTOBack)));
        assertThat(testMapstruct.getTestMapstructBackManyToOnes()).containsOnly(testManyRelPaginDTOBack);
        assertThat(testManyRelPaginDTOBack.getBackTestMapstructBackManyToOne()).isEqualTo(testMapstruct);

        testMapstruct.setTestMapstructBackManyToOnes(new HashSet<>());
        assertThat(testMapstruct.getTestMapstructBackManyToOnes()).doesNotContain(testManyRelPaginDTOBack);
        assertThat(testManyRelPaginDTOBack.getBackTestMapstructBackManyToOne()).isNull();
    }
}
