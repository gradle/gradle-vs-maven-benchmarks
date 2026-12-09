package com.mycompany.myapp.domain;

import static com.mycompany.myapp.domain.MapsIdChildEntityWithDTOTestSamples.*;
import static com.mycompany.myapp.domain.MapsIdParentEntityWithDTOTestSamples.*;
import static org.assertj.core.api.Assertions.assertThat;

import com.mycompany.myapp.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class MapsIdParentEntityWithDTOTest {

    @Test
    void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(MapsIdParentEntityWithDTO.class);
        MapsIdParentEntityWithDTO mapsIdParentEntityWithDTO1 = getMapsIdParentEntityWithDTOSample1();
        MapsIdParentEntityWithDTO mapsIdParentEntityWithDTO2 = new MapsIdParentEntityWithDTO();
        assertThat(mapsIdParentEntityWithDTO1).isNotEqualTo(mapsIdParentEntityWithDTO2);

        mapsIdParentEntityWithDTO2.setId(mapsIdParentEntityWithDTO1.getId());
        assertThat(mapsIdParentEntityWithDTO1).isEqualTo(mapsIdParentEntityWithDTO2);

        mapsIdParentEntityWithDTO2 = getMapsIdParentEntityWithDTOSample2();
        assertThat(mapsIdParentEntityWithDTO1).isNotEqualTo(mapsIdParentEntityWithDTO2);
    }

    @Test
    void mapsIdChildEntityWithDTOTest() {
        MapsIdParentEntityWithDTO mapsIdParentEntityWithDTO = getMapsIdParentEntityWithDTORandomSampleGenerator();
        MapsIdChildEntityWithDTO mapsIdChildEntityWithDTOBack = getMapsIdChildEntityWithDTORandomSampleGenerator();

        mapsIdParentEntityWithDTO.setMapsIdChildEntityWithDTO(mapsIdChildEntityWithDTOBack);
        assertThat(mapsIdParentEntityWithDTO.getMapsIdChildEntityWithDTO()).isEqualTo(mapsIdChildEntityWithDTOBack);
        assertThat(mapsIdChildEntityWithDTOBack.getMapsIdParentEntityWithDTO()).isEqualTo(mapsIdParentEntityWithDTO);

        mapsIdParentEntityWithDTO.mapsIdChildEntityWithDTO(null);
        assertThat(mapsIdParentEntityWithDTO.getMapsIdChildEntityWithDTO()).isNull();
        assertThat(mapsIdChildEntityWithDTOBack.getMapsIdParentEntityWithDTO()).isNull();
    }
}
