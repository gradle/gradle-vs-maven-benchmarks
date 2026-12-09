package com.mycompany.myapp.service.dto;

import static org.assertj.core.api.Assertions.assertThat;

import com.mycompany.myapp.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class MapsIdChildEntityWithDTODTOTest {

    @Test
    void dtoEqualsVerifier() throws Exception {
        TestUtil.equalsVerifier(MapsIdChildEntityWithDTODTO.class);
        MapsIdChildEntityWithDTODTO mapsIdChildEntityWithDTODTO1 = new MapsIdChildEntityWithDTODTO();
        mapsIdChildEntityWithDTODTO1.setId(1L);
        MapsIdChildEntityWithDTODTO mapsIdChildEntityWithDTODTO2 = new MapsIdChildEntityWithDTODTO();
        assertThat(mapsIdChildEntityWithDTODTO1).isNotEqualTo(mapsIdChildEntityWithDTODTO2);
        mapsIdChildEntityWithDTODTO2.setId(mapsIdChildEntityWithDTODTO1.getId());
        assertThat(mapsIdChildEntityWithDTODTO1).isEqualTo(mapsIdChildEntityWithDTODTO2);
        mapsIdChildEntityWithDTODTO2.setId(2L);
        assertThat(mapsIdChildEntityWithDTODTO1).isNotEqualTo(mapsIdChildEntityWithDTODTO2);
        mapsIdChildEntityWithDTODTO1.setId(null);
        assertThat(mapsIdChildEntityWithDTODTO1).isNotEqualTo(mapsIdChildEntityWithDTODTO2);
    }
}
