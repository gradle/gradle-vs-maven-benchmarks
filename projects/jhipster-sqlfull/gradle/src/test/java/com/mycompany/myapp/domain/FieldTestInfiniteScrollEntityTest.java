package com.mycompany.myapp.domain;

import static com.mycompany.myapp.domain.FieldTestInfiniteScrollEntityTestSamples.*;
import static org.assertj.core.api.Assertions.assertThat;

import com.mycompany.myapp.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class FieldTestInfiniteScrollEntityTest {

    @Test
    void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(FieldTestInfiniteScrollEntity.class);
        FieldTestInfiniteScrollEntity fieldTestInfiniteScrollEntity1 = getFieldTestInfiniteScrollEntitySample1();
        FieldTestInfiniteScrollEntity fieldTestInfiniteScrollEntity2 = new FieldTestInfiniteScrollEntity();
        assertThat(fieldTestInfiniteScrollEntity1).isNotEqualTo(fieldTestInfiniteScrollEntity2);

        fieldTestInfiniteScrollEntity2.setId(fieldTestInfiniteScrollEntity1.getId());
        assertThat(fieldTestInfiniteScrollEntity1).isEqualTo(fieldTestInfiniteScrollEntity2);

        fieldTestInfiniteScrollEntity2 = getFieldTestInfiniteScrollEntitySample2();
        assertThat(fieldTestInfiniteScrollEntity1).isNotEqualTo(fieldTestInfiniteScrollEntity2);
    }
}
