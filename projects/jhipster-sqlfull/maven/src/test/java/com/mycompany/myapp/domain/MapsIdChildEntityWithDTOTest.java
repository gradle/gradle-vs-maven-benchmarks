package com.mycompany.myapp.domain;

import static com.mycompany.myapp.domain.MapsIdChildEntityWithDTOTestSamples.*;
import static com.mycompany.myapp.domain.MapsIdGrandchildEntityWithDTOTestSamples.*;
import static com.mycompany.myapp.domain.MapsIdParentEntityWithDTOTestSamples.*;
import static org.assertj.core.api.Assertions.assertThat;

import com.mycompany.myapp.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class MapsIdChildEntityWithDTOTest {

    @Test
    void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(MapsIdChildEntityWithDTO.class);
        MapsIdChildEntityWithDTO mapsIdChildEntityWithDTO1 = getMapsIdChildEntityWithDTOSample1();
        MapsIdChildEntityWithDTO mapsIdChildEntityWithDTO2 = new MapsIdChildEntityWithDTO();
        assertThat(mapsIdChildEntityWithDTO1).isNotEqualTo(mapsIdChildEntityWithDTO2);

        mapsIdChildEntityWithDTO2.setId(mapsIdChildEntityWithDTO1.getId());
        assertThat(mapsIdChildEntityWithDTO1).isEqualTo(mapsIdChildEntityWithDTO2);

        mapsIdChildEntityWithDTO2 = getMapsIdChildEntityWithDTOSample2();
        assertThat(mapsIdChildEntityWithDTO1).isNotEqualTo(mapsIdChildEntityWithDTO2);
    }

    @Test
    void mapsIdParentEntityWithDTOTest() {
        MapsIdChildEntityWithDTO mapsIdChildEntityWithDTO = getMapsIdChildEntityWithDTORandomSampleGenerator();
        MapsIdParentEntityWithDTO mapsIdParentEntityWithDTOBack = getMapsIdParentEntityWithDTORandomSampleGenerator();

        mapsIdChildEntityWithDTO.setMapsIdParentEntityWithDTO(mapsIdParentEntityWithDTOBack);
        assertThat(mapsIdChildEntityWithDTO.getMapsIdParentEntityWithDTO()).isEqualTo(mapsIdParentEntityWithDTOBack);

        mapsIdChildEntityWithDTO.mapsIdParentEntityWithDTO(null);
        assertThat(mapsIdChildEntityWithDTO.getMapsIdParentEntityWithDTO()).isNull();
    }

    @Test
    void mapsIdGrandchildEntityWithDTOTest() {
        MapsIdChildEntityWithDTO mapsIdChildEntityWithDTO = getMapsIdChildEntityWithDTORandomSampleGenerator();
        MapsIdGrandchildEntityWithDTO mapsIdGrandchildEntityWithDTOBack = getMapsIdGrandchildEntityWithDTORandomSampleGenerator();

        mapsIdChildEntityWithDTO.setMapsIdGrandchildEntityWithDTO(mapsIdGrandchildEntityWithDTOBack);
        assertThat(mapsIdChildEntityWithDTO.getMapsIdGrandchildEntityWithDTO()).isEqualTo(mapsIdGrandchildEntityWithDTOBack);
        assertThat(mapsIdGrandchildEntityWithDTOBack.getMapsIdChildEntityWithDTO()).isEqualTo(mapsIdChildEntityWithDTO);

        mapsIdChildEntityWithDTO.mapsIdGrandchildEntityWithDTO(null);
        assertThat(mapsIdChildEntityWithDTO.getMapsIdGrandchildEntityWithDTO()).isNull();
        assertThat(mapsIdGrandchildEntityWithDTOBack.getMapsIdChildEntityWithDTO()).isNull();
    }
}
