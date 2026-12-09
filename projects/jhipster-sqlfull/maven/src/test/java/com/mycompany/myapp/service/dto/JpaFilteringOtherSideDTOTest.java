package com.mycompany.myapp.service.dto;

import static org.assertj.core.api.Assertions.assertThat;

import com.mycompany.myapp.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class JpaFilteringOtherSideDTOTest {

    @Test
    void dtoEqualsVerifier() throws Exception {
        TestUtil.equalsVerifier(JpaFilteringOtherSideDTO.class);
        JpaFilteringOtherSideDTO jpaFilteringOtherSideDTO1 = new JpaFilteringOtherSideDTO();
        jpaFilteringOtherSideDTO1.setId(1L);
        JpaFilteringOtherSideDTO jpaFilteringOtherSideDTO2 = new JpaFilteringOtherSideDTO();
        assertThat(jpaFilteringOtherSideDTO1).isNotEqualTo(jpaFilteringOtherSideDTO2);
        jpaFilteringOtherSideDTO2.setId(jpaFilteringOtherSideDTO1.getId());
        assertThat(jpaFilteringOtherSideDTO1).isEqualTo(jpaFilteringOtherSideDTO2);
        jpaFilteringOtherSideDTO2.setId(2L);
        assertThat(jpaFilteringOtherSideDTO1).isNotEqualTo(jpaFilteringOtherSideDTO2);
        jpaFilteringOtherSideDTO1.setId(null);
        assertThat(jpaFilteringOtherSideDTO1).isNotEqualTo(jpaFilteringOtherSideDTO2);
    }
}
