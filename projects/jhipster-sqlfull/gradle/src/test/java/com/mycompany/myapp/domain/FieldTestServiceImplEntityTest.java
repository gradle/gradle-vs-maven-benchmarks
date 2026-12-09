package com.mycompany.myapp.domain;

import static com.mycompany.myapp.domain.FieldTestServiceImplEntityTestSamples.*;
import static org.assertj.core.api.Assertions.assertThat;

import com.mycompany.myapp.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class FieldTestServiceImplEntityTest {

    @Test
    void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(FieldTestServiceImplEntity.class);
        FieldTestServiceImplEntity fieldTestServiceImplEntity1 = getFieldTestServiceImplEntitySample1();
        FieldTestServiceImplEntity fieldTestServiceImplEntity2 = new FieldTestServiceImplEntity();
        assertThat(fieldTestServiceImplEntity1).isNotEqualTo(fieldTestServiceImplEntity2);

        fieldTestServiceImplEntity2.setId(fieldTestServiceImplEntity1.getId());
        assertThat(fieldTestServiceImplEntity1).isEqualTo(fieldTestServiceImplEntity2);

        fieldTestServiceImplEntity2 = getFieldTestServiceImplEntitySample2();
        assertThat(fieldTestServiceImplEntity1).isNotEqualTo(fieldTestServiceImplEntity2);
    }
}
