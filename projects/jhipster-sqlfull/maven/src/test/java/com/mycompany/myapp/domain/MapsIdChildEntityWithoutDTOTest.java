package com.mycompany.myapp.domain;

import static com.mycompany.myapp.domain.MapsIdChildEntityWithoutDTOTestSamples.*;
import static com.mycompany.myapp.domain.MapsIdGrandchildEntityWithoutDTOTestSamples.*;
import static com.mycompany.myapp.domain.MapsIdParentEntityWithoutDTOTestSamples.*;
import static org.assertj.core.api.Assertions.assertThat;

import com.mycompany.myapp.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class MapsIdChildEntityWithoutDTOTest {

    @Test
    void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(MapsIdChildEntityWithoutDTO.class);
        MapsIdChildEntityWithoutDTO mapsIdChildEntityWithoutDTO1 = getMapsIdChildEntityWithoutDTOSample1();
        MapsIdChildEntityWithoutDTO mapsIdChildEntityWithoutDTO2 = new MapsIdChildEntityWithoutDTO();
        assertThat(mapsIdChildEntityWithoutDTO1).isNotEqualTo(mapsIdChildEntityWithoutDTO2);

        mapsIdChildEntityWithoutDTO2.setId(mapsIdChildEntityWithoutDTO1.getId());
        assertThat(mapsIdChildEntityWithoutDTO1).isEqualTo(mapsIdChildEntityWithoutDTO2);

        mapsIdChildEntityWithoutDTO2 = getMapsIdChildEntityWithoutDTOSample2();
        assertThat(mapsIdChildEntityWithoutDTO1).isNotEqualTo(mapsIdChildEntityWithoutDTO2);
    }

    @Test
    void mapsIdParentEntityWithoutDTOTest() {
        MapsIdChildEntityWithoutDTO mapsIdChildEntityWithoutDTO = getMapsIdChildEntityWithoutDTORandomSampleGenerator();
        MapsIdParentEntityWithoutDTO mapsIdParentEntityWithoutDTOBack = getMapsIdParentEntityWithoutDTORandomSampleGenerator();

        mapsIdChildEntityWithoutDTO.setMapsIdParentEntityWithoutDTO(mapsIdParentEntityWithoutDTOBack);
        assertThat(mapsIdChildEntityWithoutDTO.getMapsIdParentEntityWithoutDTO()).isEqualTo(mapsIdParentEntityWithoutDTOBack);

        mapsIdChildEntityWithoutDTO.mapsIdParentEntityWithoutDTO(null);
        assertThat(mapsIdChildEntityWithoutDTO.getMapsIdParentEntityWithoutDTO()).isNull();
    }

    @Test
    void mapsIdGrandchildEntityWithoutDTOTest() {
        MapsIdChildEntityWithoutDTO mapsIdChildEntityWithoutDTO = getMapsIdChildEntityWithoutDTORandomSampleGenerator();
        MapsIdGrandchildEntityWithoutDTO mapsIdGrandchildEntityWithoutDTOBack = getMapsIdGrandchildEntityWithoutDTORandomSampleGenerator();

        mapsIdChildEntityWithoutDTO.setMapsIdGrandchildEntityWithoutDTO(mapsIdGrandchildEntityWithoutDTOBack);
        assertThat(mapsIdChildEntityWithoutDTO.getMapsIdGrandchildEntityWithoutDTO()).isEqualTo(mapsIdGrandchildEntityWithoutDTOBack);
        assertThat(mapsIdGrandchildEntityWithoutDTOBack.getMapsIdChildEntityWithoutDTO()).isEqualTo(mapsIdChildEntityWithoutDTO);

        mapsIdChildEntityWithoutDTO.mapsIdGrandchildEntityWithoutDTO(null);
        assertThat(mapsIdChildEntityWithoutDTO.getMapsIdGrandchildEntityWithoutDTO()).isNull();
        assertThat(mapsIdGrandchildEntityWithoutDTOBack.getMapsIdChildEntityWithoutDTO()).isNull();
    }
}
