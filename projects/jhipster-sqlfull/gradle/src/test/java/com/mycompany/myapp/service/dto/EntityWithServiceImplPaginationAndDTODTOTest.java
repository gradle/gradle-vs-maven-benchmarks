package com.mycompany.myapp.service.dto;

import static org.assertj.core.api.Assertions.assertThat;

import com.mycompany.myapp.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class EntityWithServiceImplPaginationAndDTODTOTest {

    @Test
    void dtoEqualsVerifier() throws Exception {
        TestUtil.equalsVerifier(EntityWithServiceImplPaginationAndDTODTO.class);
        EntityWithServiceImplPaginationAndDTODTO entityWithServiceImplPaginationAndDTODTO1 = new EntityWithServiceImplPaginationAndDTODTO();
        entityWithServiceImplPaginationAndDTODTO1.setId(1L);
        EntityWithServiceImplPaginationAndDTODTO entityWithServiceImplPaginationAndDTODTO2 = new EntityWithServiceImplPaginationAndDTODTO();
        assertThat(entityWithServiceImplPaginationAndDTODTO1).isNotEqualTo(entityWithServiceImplPaginationAndDTODTO2);
        entityWithServiceImplPaginationAndDTODTO2.setId(entityWithServiceImplPaginationAndDTODTO1.getId());
        assertThat(entityWithServiceImplPaginationAndDTODTO1).isEqualTo(entityWithServiceImplPaginationAndDTODTO2);
        entityWithServiceImplPaginationAndDTODTO2.setId(2L);
        assertThat(entityWithServiceImplPaginationAndDTODTO1).isNotEqualTo(entityWithServiceImplPaginationAndDTODTO2);
        entityWithServiceImplPaginationAndDTODTO1.setId(null);
        assertThat(entityWithServiceImplPaginationAndDTODTO1).isNotEqualTo(entityWithServiceImplPaginationAndDTODTO2);
    }
}
