package com.mycompany.myapp.service.dto;

import static org.assertj.core.api.Assertions.assertThat;

import com.mycompany.myapp.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class EntityWithServiceImplAndDTODTOTest {

    @Test
    void dtoEqualsVerifier() throws Exception {
        TestUtil.equalsVerifier(EntityWithServiceImplAndDTODTO.class);
        EntityWithServiceImplAndDTODTO entityWithServiceImplAndDTODTO1 = new EntityWithServiceImplAndDTODTO();
        entityWithServiceImplAndDTODTO1.setId(1L);
        EntityWithServiceImplAndDTODTO entityWithServiceImplAndDTODTO2 = new EntityWithServiceImplAndDTODTO();
        assertThat(entityWithServiceImplAndDTODTO1).isNotEqualTo(entityWithServiceImplAndDTODTO2);
        entityWithServiceImplAndDTODTO2.setId(entityWithServiceImplAndDTODTO1.getId());
        assertThat(entityWithServiceImplAndDTODTO1).isEqualTo(entityWithServiceImplAndDTODTO2);
        entityWithServiceImplAndDTODTO2.setId(2L);
        assertThat(entityWithServiceImplAndDTODTO1).isNotEqualTo(entityWithServiceImplAndDTODTO2);
        entityWithServiceImplAndDTODTO1.setId(null);
        assertThat(entityWithServiceImplAndDTODTO1).isNotEqualTo(entityWithServiceImplAndDTODTO2);
    }
}
