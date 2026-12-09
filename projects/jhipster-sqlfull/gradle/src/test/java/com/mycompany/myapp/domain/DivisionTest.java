package com.mycompany.myapp.domain;

import static com.mycompany.myapp.domain.DivisionTestSamples.*;
import static com.mycompany.myapp.domain.PlaceTestSamples.*;
import static com.mycompany.myapp.domain.TestTwoRelationshipsSameEntityTestSamples.*;
import static org.assertj.core.api.Assertions.assertThat;

import com.mycompany.myapp.web.rest.TestUtil;
import java.util.HashSet;
import java.util.Set;
import org.junit.jupiter.api.Test;

class DivisionTest {

    @Test
    void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(Division.class);
        Division division1 = getDivisionSample1();
        Division division2 = new Division();
        assertThat(division1).isNotEqualTo(division2);

        division2.setId(division1.getId());
        assertThat(division1).isEqualTo(division2);

        division2 = getDivisionSample2();
        assertThat(division1).isNotEqualTo(division2);
    }

    @Test
    void divisionsPlaceTest() {
        Division division = getDivisionRandomSampleGenerator();
        Place placeBack = getPlaceRandomSampleGenerator();

        division.addDivisionsPlace(placeBack);
        assertThat(division.getDivisionsPlaces()).containsOnly(placeBack);
        assertThat(placeBack.getOwner()).isEqualTo(division);

        division.removeDivisionsPlace(placeBack);
        assertThat(division.getDivisionsPlaces()).doesNotContain(placeBack);
        assertThat(placeBack.getOwner()).isNull();

        division.divisionsPlaces(new HashSet<>(Set.of(placeBack)));
        assertThat(division.getDivisionsPlaces()).containsOnly(placeBack);
        assertThat(placeBack.getOwner()).isEqualTo(division);

        division.setDivisionsPlaces(new HashSet<>());
        assertThat(division.getDivisionsPlaces()).doesNotContain(placeBack);
        assertThat(placeBack.getOwner()).isNull();
    }

    @Test
    void preferredPlaceTest() {
        Division division = getDivisionRandomSampleGenerator();
        Place placeBack = getPlaceRandomSampleGenerator();

        division.addPreferredPlace(placeBack);
        assertThat(division.getPreferredPlaces()).containsOnly(placeBack);
        assertThat(placeBack.getPreferredDivisions()).containsOnly(division);

        division.removePreferredPlace(placeBack);
        assertThat(division.getPreferredPlaces()).doesNotContain(placeBack);
        assertThat(placeBack.getPreferredDivisions()).doesNotContain(division);

        division.preferredPlaces(new HashSet<>(Set.of(placeBack)));
        assertThat(division.getPreferredPlaces()).containsOnly(placeBack);
        assertThat(placeBack.getPreferredDivisions()).containsOnly(division);

        division.setPreferredPlaces(new HashSet<>());
        assertThat(division.getPreferredPlaces()).doesNotContain(placeBack);
        assertThat(placeBack.getPreferredDivisions()).doesNotContain(division);
    }

    @Test
    void firstTestTwoRelationshipsSameEntityTest() {
        Division division = getDivisionRandomSampleGenerator();
        TestTwoRelationshipsSameEntity testTwoRelationshipsSameEntityBack = getTestTwoRelationshipsSameEntityRandomSampleGenerator();

        division.addFirstTestTwoRelationshipsSameEntity(testTwoRelationshipsSameEntityBack);
        assertThat(division.getFirstTestTwoRelationshipsSameEntities()).containsOnly(testTwoRelationshipsSameEntityBack);
        assertThat(testTwoRelationshipsSameEntityBack.getFirstUniqueRequiredRelation()).isEqualTo(division);

        division.removeFirstTestTwoRelationshipsSameEntity(testTwoRelationshipsSameEntityBack);
        assertThat(division.getFirstTestTwoRelationshipsSameEntities()).doesNotContain(testTwoRelationshipsSameEntityBack);
        assertThat(testTwoRelationshipsSameEntityBack.getFirstUniqueRequiredRelation()).isNull();

        division.firstTestTwoRelationshipsSameEntities(new HashSet<>(Set.of(testTwoRelationshipsSameEntityBack)));
        assertThat(division.getFirstTestTwoRelationshipsSameEntities()).containsOnly(testTwoRelationshipsSameEntityBack);
        assertThat(testTwoRelationshipsSameEntityBack.getFirstUniqueRequiredRelation()).isEqualTo(division);

        division.setFirstTestTwoRelationshipsSameEntities(new HashSet<>());
        assertThat(division.getFirstTestTwoRelationshipsSameEntities()).doesNotContain(testTwoRelationshipsSameEntityBack);
        assertThat(testTwoRelationshipsSameEntityBack.getFirstUniqueRequiredRelation()).isNull();
    }

    @Test
    void secondTestTwoRelationshipsSameEntityTest() {
        Division division = getDivisionRandomSampleGenerator();
        TestTwoRelationshipsSameEntity testTwoRelationshipsSameEntityBack = getTestTwoRelationshipsSameEntityRandomSampleGenerator();

        division.addSecondTestTwoRelationshipsSameEntity(testTwoRelationshipsSameEntityBack);
        assertThat(division.getSecondTestTwoRelationshipsSameEntities()).containsOnly(testTwoRelationshipsSameEntityBack);
        assertThat(testTwoRelationshipsSameEntityBack.getSecondUniqueRequiredRelation()).isEqualTo(division);

        division.removeSecondTestTwoRelationshipsSameEntity(testTwoRelationshipsSameEntityBack);
        assertThat(division.getSecondTestTwoRelationshipsSameEntities()).doesNotContain(testTwoRelationshipsSameEntityBack);
        assertThat(testTwoRelationshipsSameEntityBack.getSecondUniqueRequiredRelation()).isNull();

        division.secondTestTwoRelationshipsSameEntities(new HashSet<>(Set.of(testTwoRelationshipsSameEntityBack)));
        assertThat(division.getSecondTestTwoRelationshipsSameEntities()).containsOnly(testTwoRelationshipsSameEntityBack);
        assertThat(testTwoRelationshipsSameEntityBack.getSecondUniqueRequiredRelation()).isEqualTo(division);

        division.setSecondTestTwoRelationshipsSameEntities(new HashSet<>());
        assertThat(division.getSecondTestTwoRelationshipsSameEntities()).doesNotContain(testTwoRelationshipsSameEntityBack);
        assertThat(testTwoRelationshipsSameEntityBack.getSecondUniqueRequiredRelation()).isNull();
    }
}
