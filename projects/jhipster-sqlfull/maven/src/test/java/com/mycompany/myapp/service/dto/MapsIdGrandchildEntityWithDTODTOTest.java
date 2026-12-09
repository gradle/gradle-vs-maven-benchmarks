package com.mycompany.myapp.service.dto;

import static org.assertj.core.api.Assertions.assertThat;

import com.mycompany.myapp.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class MapsIdGrandchildEntityWithDTODTOTest {

    @Test
    void dtoEqualsVerifier() throws Exception {
        TestUtil.equalsVerifier(MapsIdGrandchildEntityWithDTODTO.class);
        MapsIdGrandchildEntityWithDTODTO mapsIdGrandchildEntityWithDTODTO1 = new MapsIdGrandchildEntityWithDTODTO();
        mapsIdGrandchildEntityWithDTODTO1.setId(1L);
        MapsIdGrandchildEntityWithDTODTO mapsIdGrandchildEntityWithDTODTO2 = new MapsIdGrandchildEntityWithDTODTO();
        assertThat(mapsIdGrandchildEntityWithDTODTO1).isNotEqualTo(mapsIdGrandchildEntityWithDTODTO2);
        mapsIdGrandchildEntityWithDTODTO2.setId(mapsIdGrandchildEntityWithDTODTO1.getId());
        assertThat(mapsIdGrandchildEntityWithDTODTO1).isEqualTo(mapsIdGrandchildEntityWithDTODTO2);
        mapsIdGrandchildEntityWithDTODTO2.setId(2L);
        assertThat(mapsIdGrandchildEntityWithDTODTO1).isNotEqualTo(mapsIdGrandchildEntityWithDTODTO2);
        mapsIdGrandchildEntityWithDTODTO1.setId(null);
        assertThat(mapsIdGrandchildEntityWithDTODTO1).isNotEqualTo(mapsIdGrandchildEntityWithDTODTO2);
    }
}
