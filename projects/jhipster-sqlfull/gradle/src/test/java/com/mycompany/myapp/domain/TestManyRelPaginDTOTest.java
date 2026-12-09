package com.mycompany.myapp.domain;

import static com.mycompany.myapp.domain.TestManyRelPaginDTOTestSamples.*;
import static com.mycompany.myapp.domain.TestMapstructTestSamples.*;
import static org.assertj.core.api.Assertions.assertThat;

import com.mycompany.myapp.web.rest.TestUtil;
import java.util.HashSet;
import java.util.Set;
import org.junit.jupiter.api.Test;

class TestManyRelPaginDTOTest {

    @Test
    void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(TestManyRelPaginDTO.class);
        TestManyRelPaginDTO testManyRelPaginDTO1 = getTestManyRelPaginDTOSample1();
        TestManyRelPaginDTO testManyRelPaginDTO2 = new TestManyRelPaginDTO();
        assertThat(testManyRelPaginDTO1).isNotEqualTo(testManyRelPaginDTO2);

        testManyRelPaginDTO2.setId(testManyRelPaginDTO1.getId());
        assertThat(testManyRelPaginDTO1).isEqualTo(testManyRelPaginDTO2);

        testManyRelPaginDTO2 = getTestManyRelPaginDTOSample2();
        assertThat(testManyRelPaginDTO1).isNotEqualTo(testManyRelPaginDTO2);
    }

    @Test
    void backTestMapstructOwnerOneToOneTest() {
        TestManyRelPaginDTO testManyRelPaginDTO = getTestManyRelPaginDTORandomSampleGenerator();
        TestMapstruct testMapstructBack = getTestMapstructRandomSampleGenerator();

        testManyRelPaginDTO.setBackTestMapstructOwnerOneToOne(testMapstructBack);
        assertThat(testManyRelPaginDTO.getBackTestMapstructOwnerOneToOne()).isEqualTo(testMapstructBack);
        assertThat(testMapstructBack.getTestMapstructOwnerOneToOne()).isEqualTo(testManyRelPaginDTO);

        testManyRelPaginDTO.backTestMapstructOwnerOneToOne(null);
        assertThat(testManyRelPaginDTO.getBackTestMapstructOwnerOneToOne()).isNull();
        assertThat(testMapstructBack.getTestMapstructOwnerOneToOne()).isNull();
    }

    @Test
    void backTestMapstructOwnerManyToManyTest() {
        TestManyRelPaginDTO testManyRelPaginDTO = getTestManyRelPaginDTORandomSampleGenerator();
        TestMapstruct testMapstructBack = getTestMapstructRandomSampleGenerator();

        testManyRelPaginDTO.addBackTestMapstructOwnerManyToMany(testMapstructBack);
        assertThat(testManyRelPaginDTO.getBackTestMapstructOwnerManyToManies()).containsOnly(testMapstructBack);
        assertThat(testMapstructBack.getTestMapstructOwnerManyToManies()).containsOnly(testManyRelPaginDTO);

        testManyRelPaginDTO.removeBackTestMapstructOwnerManyToMany(testMapstructBack);
        assertThat(testManyRelPaginDTO.getBackTestMapstructOwnerManyToManies()).doesNotContain(testMapstructBack);
        assertThat(testMapstructBack.getTestMapstructOwnerManyToManies()).doesNotContain(testManyRelPaginDTO);

        testManyRelPaginDTO.backTestMapstructOwnerManyToManies(new HashSet<>(Set.of(testMapstructBack)));
        assertThat(testManyRelPaginDTO.getBackTestMapstructOwnerManyToManies()).containsOnly(testMapstructBack);
        assertThat(testMapstructBack.getTestMapstructOwnerManyToManies()).containsOnly(testManyRelPaginDTO);

        testManyRelPaginDTO.setBackTestMapstructOwnerManyToManies(new HashSet<>());
        assertThat(testManyRelPaginDTO.getBackTestMapstructOwnerManyToManies()).doesNotContain(testMapstructBack);
        assertThat(testMapstructBack.getTestMapstructOwnerManyToManies()).doesNotContain(testManyRelPaginDTO);
    }

    @Test
    void backTestMapstructOwnerManyToOneTest() {
        TestManyRelPaginDTO testManyRelPaginDTO = getTestManyRelPaginDTORandomSampleGenerator();
        TestMapstruct testMapstructBack = getTestMapstructRandomSampleGenerator();

        testManyRelPaginDTO.addBackTestMapstructOwnerManyToOne(testMapstructBack);
        assertThat(testManyRelPaginDTO.getBackTestMapstructOwnerManyToOnes()).containsOnly(testMapstructBack);
        assertThat(testMapstructBack.getTestMapstructOwnerManyToOne()).isEqualTo(testManyRelPaginDTO);

        testManyRelPaginDTO.removeBackTestMapstructOwnerManyToOne(testMapstructBack);
        assertThat(testManyRelPaginDTO.getBackTestMapstructOwnerManyToOnes()).doesNotContain(testMapstructBack);
        assertThat(testMapstructBack.getTestMapstructOwnerManyToOne()).isNull();

        testManyRelPaginDTO.backTestMapstructOwnerManyToOnes(new HashSet<>(Set.of(testMapstructBack)));
        assertThat(testManyRelPaginDTO.getBackTestMapstructOwnerManyToOnes()).containsOnly(testMapstructBack);
        assertThat(testMapstructBack.getTestMapstructOwnerManyToOne()).isEqualTo(testManyRelPaginDTO);

        testManyRelPaginDTO.setBackTestMapstructOwnerManyToOnes(new HashSet<>());
        assertThat(testManyRelPaginDTO.getBackTestMapstructOwnerManyToOnes()).doesNotContain(testMapstructBack);
        assertThat(testMapstructBack.getTestMapstructOwnerManyToOne()).isNull();
    }

    @Test
    void backTestMapstructBackOneToOneTest() {
        TestManyRelPaginDTO testManyRelPaginDTO = getTestManyRelPaginDTORandomSampleGenerator();
        TestMapstruct testMapstructBack = getTestMapstructRandomSampleGenerator();

        testManyRelPaginDTO.setBackTestMapstructBackOneToOne(testMapstructBack);
        assertThat(testManyRelPaginDTO.getBackTestMapstructBackOneToOne()).isEqualTo(testMapstructBack);

        testManyRelPaginDTO.backTestMapstructBackOneToOne(null);
        assertThat(testManyRelPaginDTO.getBackTestMapstructBackOneToOne()).isNull();
    }

    @Test
    void backTestMapstructBackManyToManyTest() {
        TestManyRelPaginDTO testManyRelPaginDTO = getTestManyRelPaginDTORandomSampleGenerator();
        TestMapstruct testMapstructBack = getTestMapstructRandomSampleGenerator();

        testManyRelPaginDTO.addBackTestMapstructBackManyToMany(testMapstructBack);
        assertThat(testManyRelPaginDTO.getBackTestMapstructBackManyToManies()).containsOnly(testMapstructBack);

        testManyRelPaginDTO.removeBackTestMapstructBackManyToMany(testMapstructBack);
        assertThat(testManyRelPaginDTO.getBackTestMapstructBackManyToManies()).doesNotContain(testMapstructBack);

        testManyRelPaginDTO.backTestMapstructBackManyToManies(new HashSet<>(Set.of(testMapstructBack)));
        assertThat(testManyRelPaginDTO.getBackTestMapstructBackManyToManies()).containsOnly(testMapstructBack);

        testManyRelPaginDTO.setBackTestMapstructBackManyToManies(new HashSet<>());
        assertThat(testManyRelPaginDTO.getBackTestMapstructBackManyToManies()).doesNotContain(testMapstructBack);
    }

    @Test
    void backTestMapstructBackManyToOneTest() {
        TestManyRelPaginDTO testManyRelPaginDTO = getTestManyRelPaginDTORandomSampleGenerator();
        TestMapstruct testMapstructBack = getTestMapstructRandomSampleGenerator();

        testManyRelPaginDTO.setBackTestMapstructBackManyToOne(testMapstructBack);
        assertThat(testManyRelPaginDTO.getBackTestMapstructBackManyToOne()).isEqualTo(testMapstructBack);

        testManyRelPaginDTO.backTestMapstructBackManyToOne(null);
        assertThat(testManyRelPaginDTO.getBackTestMapstructBackManyToOne()).isNull();
    }
}
