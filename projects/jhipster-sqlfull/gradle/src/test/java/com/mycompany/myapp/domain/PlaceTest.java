package com.mycompany.myapp.domain;

import static com.mycompany.myapp.domain.DivisionTestSamples.*;
import static com.mycompany.myapp.domain.PlaceTestSamples.*;
import static org.assertj.core.api.Assertions.assertThat;

import com.mycompany.myapp.web.rest.TestUtil;
import java.util.HashSet;
import java.util.Set;
import org.junit.jupiter.api.Test;

class PlaceTest {

    @Test
    void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(Place.class);
        Place place1 = getPlaceSample1();
        Place place2 = new Place();
        assertThat(place1).isNotEqualTo(place2);

        place2.setId(place1.getId());
        assertThat(place1).isEqualTo(place2);

        place2 = getPlaceSample2();
        assertThat(place1).isNotEqualTo(place2);
    }

    @Test
    void preferredDivisionTest() {
        Place place = getPlaceRandomSampleGenerator();
        Division divisionBack = getDivisionRandomSampleGenerator();

        place.addPreferredDivision(divisionBack);
        assertThat(place.getPreferredDivisions()).containsOnly(divisionBack);

        place.removePreferredDivision(divisionBack);
        assertThat(place.getPreferredDivisions()).doesNotContain(divisionBack);

        place.preferredDivisions(new HashSet<>(Set.of(divisionBack)));
        assertThat(place.getPreferredDivisions()).containsOnly(divisionBack);

        place.setPreferredDivisions(new HashSet<>());
        assertThat(place.getPreferredDivisions()).doesNotContain(divisionBack);
    }

    @Test
    void ownerTest() {
        Place place = getPlaceRandomSampleGenerator();
        Division divisionBack = getDivisionRandomSampleGenerator();

        place.setOwner(divisionBack);
        assertThat(place.getOwner()).isEqualTo(divisionBack);

        place.owner(null);
        assertThat(place.getOwner()).isNull();
    }
}
