package com.mycompany.myapp.service.dto;

import static org.assertj.core.api.Assertions.assertThat;

import com.mycompany.myapp.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class JpaFilteringRelationshipDTOTest {

    @Test
    void dtoEqualsVerifier() throws Exception {
        TestUtil.equalsVerifier(JpaFilteringRelationshipDTO.class);
        JpaFilteringRelationshipDTO jpaFilteringRelationshipDTO1 = new JpaFilteringRelationshipDTO();
        jpaFilteringRelationshipDTO1.setId(1L);
        JpaFilteringRelationshipDTO jpaFilteringRelationshipDTO2 = new JpaFilteringRelationshipDTO();
        assertThat(jpaFilteringRelationshipDTO1).isNotEqualTo(jpaFilteringRelationshipDTO2);
        jpaFilteringRelationshipDTO2.setId(jpaFilteringRelationshipDTO1.getId());
        assertThat(jpaFilteringRelationshipDTO1).isEqualTo(jpaFilteringRelationshipDTO2);
        jpaFilteringRelationshipDTO2.setId(2L);
        assertThat(jpaFilteringRelationshipDTO1).isNotEqualTo(jpaFilteringRelationshipDTO2);
        jpaFilteringRelationshipDTO1.setId(null);
        assertThat(jpaFilteringRelationshipDTO1).isNotEqualTo(jpaFilteringRelationshipDTO2);
    }
}
