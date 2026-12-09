package com.mycompany.myapp.domain;

import static com.mycompany.myapp.domain.EntityWithDTOTestSamples.*;
import static org.assertj.core.api.Assertions.assertThat;

import com.mycompany.myapp.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class EntityWithDTOTest {

    @Test
    void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(EntityWithDTO.class);
        EntityWithDTO entityWithDTO1 = getEntityWithDTOSample1();
        EntityWithDTO entityWithDTO2 = new EntityWithDTO();
        assertThat(entityWithDTO1).isNotEqualTo(entityWithDTO2);

        entityWithDTO2.setId(entityWithDTO1.getId());
        assertThat(entityWithDTO1).isEqualTo(entityWithDTO2);

        entityWithDTO2 = getEntityWithDTOSample2();
        assertThat(entityWithDTO1).isNotEqualTo(entityWithDTO2);
    }
}
