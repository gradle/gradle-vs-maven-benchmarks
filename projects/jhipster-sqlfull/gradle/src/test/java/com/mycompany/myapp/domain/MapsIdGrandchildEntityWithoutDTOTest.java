package com.mycompany.myapp.domain;

import static com.mycompany.myapp.domain.MapsIdChildEntityWithoutDTOTestSamples.*;
import static com.mycompany.myapp.domain.MapsIdGrandchildEntityWithoutDTOTestSamples.*;
import static org.assertj.core.api.Assertions.assertThat;

import com.mycompany.myapp.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class MapsIdGrandchildEntityWithoutDTOTest {

    @Test
    void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(MapsIdGrandchildEntityWithoutDTO.class);
        MapsIdGrandchildEntityWithoutDTO mapsIdGrandchildEntityWithoutDTO1 = getMapsIdGrandchildEntityWithoutDTOSample1();
        MapsIdGrandchildEntityWithoutDTO mapsIdGrandchildEntityWithoutDTO2 = new MapsIdGrandchildEntityWithoutDTO();
        assertThat(mapsIdGrandchildEntityWithoutDTO1).isNotEqualTo(mapsIdGrandchildEntityWithoutDTO2);

        mapsIdGrandchildEntityWithoutDTO2.setId(mapsIdGrandchildEntityWithoutDTO1.getId());
        assertThat(mapsIdGrandchildEntityWithoutDTO1).isEqualTo(mapsIdGrandchildEntityWithoutDTO2);

        mapsIdGrandchildEntityWithoutDTO2 = getMapsIdGrandchildEntityWithoutDTOSample2();
        assertThat(mapsIdGrandchildEntityWithoutDTO1).isNotEqualTo(mapsIdGrandchildEntityWithoutDTO2);
    }

    @Test
    void mapsIdChildEntityWithoutDTOTest() {
        MapsIdGrandchildEntityWithoutDTO mapsIdGrandchildEntityWithoutDTO = getMapsIdGrandchildEntityWithoutDTORandomSampleGenerator();
        MapsIdChildEntityWithoutDTO mapsIdChildEntityWithoutDTOBack = getMapsIdChildEntityWithoutDTORandomSampleGenerator();

        mapsIdGrandchildEntityWithoutDTO.setMapsIdChildEntityWithoutDTO(mapsIdChildEntityWithoutDTOBack);
        assertThat(mapsIdGrandchildEntityWithoutDTO.getMapsIdChildEntityWithoutDTO()).isEqualTo(mapsIdChildEntityWithoutDTOBack);

        mapsIdGrandchildEntityWithoutDTO.mapsIdChildEntityWithoutDTO(null);
        assertThat(mapsIdGrandchildEntityWithoutDTO.getMapsIdChildEntityWithoutDTO()).isNull();
    }
}
