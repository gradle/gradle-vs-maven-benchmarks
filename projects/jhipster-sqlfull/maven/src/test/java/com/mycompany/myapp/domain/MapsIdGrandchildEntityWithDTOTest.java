package com.mycompany.myapp.domain;

import static com.mycompany.myapp.domain.MapsIdChildEntityWithDTOTestSamples.*;
import static com.mycompany.myapp.domain.MapsIdGrandchildEntityWithDTOTestSamples.*;
import static org.assertj.core.api.Assertions.assertThat;

import com.mycompany.myapp.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class MapsIdGrandchildEntityWithDTOTest {

    @Test
    void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(MapsIdGrandchildEntityWithDTO.class);
        MapsIdGrandchildEntityWithDTO mapsIdGrandchildEntityWithDTO1 = getMapsIdGrandchildEntityWithDTOSample1();
        MapsIdGrandchildEntityWithDTO mapsIdGrandchildEntityWithDTO2 = new MapsIdGrandchildEntityWithDTO();
        assertThat(mapsIdGrandchildEntityWithDTO1).isNotEqualTo(mapsIdGrandchildEntityWithDTO2);

        mapsIdGrandchildEntityWithDTO2.setId(mapsIdGrandchildEntityWithDTO1.getId());
        assertThat(mapsIdGrandchildEntityWithDTO1).isEqualTo(mapsIdGrandchildEntityWithDTO2);

        mapsIdGrandchildEntityWithDTO2 = getMapsIdGrandchildEntityWithDTOSample2();
        assertThat(mapsIdGrandchildEntityWithDTO1).isNotEqualTo(mapsIdGrandchildEntityWithDTO2);
    }

    @Test
    void mapsIdChildEntityWithDTOTest() {
        MapsIdGrandchildEntityWithDTO mapsIdGrandchildEntityWithDTO = getMapsIdGrandchildEntityWithDTORandomSampleGenerator();
        MapsIdChildEntityWithDTO mapsIdChildEntityWithDTOBack = getMapsIdChildEntityWithDTORandomSampleGenerator();

        mapsIdGrandchildEntityWithDTO.setMapsIdChildEntityWithDTO(mapsIdChildEntityWithDTOBack);
        assertThat(mapsIdGrandchildEntityWithDTO.getMapsIdChildEntityWithDTO()).isEqualTo(mapsIdChildEntityWithDTOBack);

        mapsIdGrandchildEntityWithDTO.mapsIdChildEntityWithDTO(null);
        assertThat(mapsIdGrandchildEntityWithDTO.getMapsIdChildEntityWithDTO()).isNull();
    }
}
