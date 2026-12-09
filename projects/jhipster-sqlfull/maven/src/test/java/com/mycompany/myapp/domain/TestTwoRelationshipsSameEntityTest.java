package com.mycompany.myapp.domain;

import static com.mycompany.myapp.domain.DivisionTestSamples.*;
import static com.mycompany.myapp.domain.TestEntityTestSamples.*;
import static com.mycompany.myapp.domain.TestTwoRelationshipsSameEntityTestSamples.*;
import static org.assertj.core.api.Assertions.assertThat;

import com.mycompany.myapp.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class TestTwoRelationshipsSameEntityTest {

    @Test
    void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(TestTwoRelationshipsSameEntity.class);
        TestTwoRelationshipsSameEntity testTwoRelationshipsSameEntity1 = getTestTwoRelationshipsSameEntitySample1();
        TestTwoRelationshipsSameEntity testTwoRelationshipsSameEntity2 = new TestTwoRelationshipsSameEntity();
        assertThat(testTwoRelationshipsSameEntity1).isNotEqualTo(testTwoRelationshipsSameEntity2);

        testTwoRelationshipsSameEntity2.setId(testTwoRelationshipsSameEntity1.getId());
        assertThat(testTwoRelationshipsSameEntity1).isEqualTo(testTwoRelationshipsSameEntity2);

        testTwoRelationshipsSameEntity2 = getTestTwoRelationshipsSameEntitySample2();
        assertThat(testTwoRelationshipsSameEntity1).isNotEqualTo(testTwoRelationshipsSameEntity2);
    }

    @Test
    void firstRelationshipTest() {
        TestTwoRelationshipsSameEntity testTwoRelationshipsSameEntity = getTestTwoRelationshipsSameEntityRandomSampleGenerator();
        TestEntity testEntityBack = getTestEntityRandomSampleGenerator();

        testTwoRelationshipsSameEntity.setFirstRelationship(testEntityBack);
        assertThat(testTwoRelationshipsSameEntity.getFirstRelationship()).isEqualTo(testEntityBack);

        testTwoRelationshipsSameEntity.firstRelationship(null);
        assertThat(testTwoRelationshipsSameEntity.getFirstRelationship()).isNull();
    }

    @Test
    void secondRelationshipTest() {
        TestTwoRelationshipsSameEntity testTwoRelationshipsSameEntity = getTestTwoRelationshipsSameEntityRandomSampleGenerator();
        TestEntity testEntityBack = getTestEntityRandomSampleGenerator();

        testTwoRelationshipsSameEntity.setSecondRelationship(testEntityBack);
        assertThat(testTwoRelationshipsSameEntity.getSecondRelationship()).isEqualTo(testEntityBack);

        testTwoRelationshipsSameEntity.secondRelationship(null);
        assertThat(testTwoRelationshipsSameEntity.getSecondRelationship()).isNull();
    }

    @Test
    void firstUniqueRequiredRelationTest() {
        TestTwoRelationshipsSameEntity testTwoRelationshipsSameEntity = getTestTwoRelationshipsSameEntityRandomSampleGenerator();
        Division divisionBack = getDivisionRandomSampleGenerator();

        testTwoRelationshipsSameEntity.setFirstUniqueRequiredRelation(divisionBack);
        assertThat(testTwoRelationshipsSameEntity.getFirstUniqueRequiredRelation()).isEqualTo(divisionBack);

        testTwoRelationshipsSameEntity.firstUniqueRequiredRelation(null);
        assertThat(testTwoRelationshipsSameEntity.getFirstUniqueRequiredRelation()).isNull();
    }

    @Test
    void secondUniqueRequiredRelationTest() {
        TestTwoRelationshipsSameEntity testTwoRelationshipsSameEntity = getTestTwoRelationshipsSameEntityRandomSampleGenerator();
        Division divisionBack = getDivisionRandomSampleGenerator();

        testTwoRelationshipsSameEntity.setSecondUniqueRequiredRelation(divisionBack);
        assertThat(testTwoRelationshipsSameEntity.getSecondUniqueRequiredRelation()).isEqualTo(divisionBack);

        testTwoRelationshipsSameEntity.secondUniqueRequiredRelation(null);
        assertThat(testTwoRelationshipsSameEntity.getSecondUniqueRequiredRelation()).isNull();
    }
}
