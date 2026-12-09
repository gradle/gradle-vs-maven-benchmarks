package com.mycompany.myapp.domain;

import static com.mycompany.myapp.domain.MapsIdChildEntityWithoutDTOTestSamples.*;
import static com.mycompany.myapp.domain.MapsIdParentEntityWithoutDTOTestSamples.*;
import static org.assertj.core.api.Assertions.assertThat;

import com.mycompany.myapp.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class MapsIdParentEntityWithoutDTOTest {

    @Test
    void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(MapsIdParentEntityWithoutDTO.class);
        MapsIdParentEntityWithoutDTO mapsIdParentEntityWithoutDTO1 = getMapsIdParentEntityWithoutDTOSample1();
        MapsIdParentEntityWithoutDTO mapsIdParentEntityWithoutDTO2 = new MapsIdParentEntityWithoutDTO();
        assertThat(mapsIdParentEntityWithoutDTO1).isNotEqualTo(mapsIdParentEntityWithoutDTO2);

        mapsIdParentEntityWithoutDTO2.setId(mapsIdParentEntityWithoutDTO1.getId());
        assertThat(mapsIdParentEntityWithoutDTO1).isEqualTo(mapsIdParentEntityWithoutDTO2);

        mapsIdParentEntityWithoutDTO2 = getMapsIdParentEntityWithoutDTOSample2();
        assertThat(mapsIdParentEntityWithoutDTO1).isNotEqualTo(mapsIdParentEntityWithoutDTO2);
    }

    @Test
    void mapsIdChildEntityWithoutDTOTest() {
        MapsIdParentEntityWithoutDTO mapsIdParentEntityWithoutDTO = getMapsIdParentEntityWithoutDTORandomSampleGenerator();
        MapsIdChildEntityWithoutDTO mapsIdChildEntityWithoutDTOBack = getMapsIdChildEntityWithoutDTORandomSampleGenerator();

        mapsIdParentEntityWithoutDTO.setMapsIdChildEntityWithoutDTO(mapsIdChildEntityWithoutDTOBack);
        assertThat(mapsIdParentEntityWithoutDTO.getMapsIdChildEntityWithoutDTO()).isEqualTo(mapsIdChildEntityWithoutDTOBack);
        assertThat(mapsIdChildEntityWithoutDTOBack.getMapsIdParentEntityWithoutDTO()).isEqualTo(mapsIdParentEntityWithoutDTO);

        mapsIdParentEntityWithoutDTO.mapsIdChildEntityWithoutDTO(null);
        assertThat(mapsIdParentEntityWithoutDTO.getMapsIdChildEntityWithoutDTO()).isNull();
        assertThat(mapsIdChildEntityWithoutDTOBack.getMapsIdParentEntityWithoutDTO()).isNull();
    }
}
