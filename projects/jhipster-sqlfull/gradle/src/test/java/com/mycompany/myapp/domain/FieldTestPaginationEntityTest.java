package com.mycompany.myapp.domain;

import static com.mycompany.myapp.domain.FieldTestPaginationEntityTestSamples.*;
import static org.assertj.core.api.Assertions.assertThat;

import com.mycompany.myapp.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class FieldTestPaginationEntityTest {

    @Test
    void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(FieldTestPaginationEntity.class);
        FieldTestPaginationEntity fieldTestPaginationEntity1 = getFieldTestPaginationEntitySample1();
        FieldTestPaginationEntity fieldTestPaginationEntity2 = new FieldTestPaginationEntity();
        assertThat(fieldTestPaginationEntity1).isNotEqualTo(fieldTestPaginationEntity2);

        fieldTestPaginationEntity2.setId(fieldTestPaginationEntity1.getId());
        assertThat(fieldTestPaginationEntity1).isEqualTo(fieldTestPaginationEntity2);

        fieldTestPaginationEntity2 = getFieldTestPaginationEntitySample2();
        assertThat(fieldTestPaginationEntity1).isNotEqualTo(fieldTestPaginationEntity2);
    }
}
