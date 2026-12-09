package com.mycompany.myapp.domain;

import static com.mycompany.myapp.domain.FieldTestEntityTestSamples.*;
import static org.assertj.core.api.Assertions.assertThat;

import com.mycompany.myapp.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class FieldTestEntityTest {

    @Test
    void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(FieldTestEntity.class);
        FieldTestEntity fieldTestEntity1 = getFieldTestEntitySample1();
        FieldTestEntity fieldTestEntity2 = new FieldTestEntity();
        assertThat(fieldTestEntity1).isNotEqualTo(fieldTestEntity2);

        fieldTestEntity2.setId(fieldTestEntity1.getId());
        assertThat(fieldTestEntity1).isEqualTo(fieldTestEntity2);

        fieldTestEntity2 = getFieldTestEntitySample2();
        assertThat(fieldTestEntity1).isNotEqualTo(fieldTestEntity2);
    }
}
