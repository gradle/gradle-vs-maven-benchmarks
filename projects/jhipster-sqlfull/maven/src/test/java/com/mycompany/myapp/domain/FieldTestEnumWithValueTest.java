package com.mycompany.myapp.domain;

import static com.mycompany.myapp.domain.FieldTestEnumWithValueTestSamples.*;
import static org.assertj.core.api.Assertions.assertThat;

import com.mycompany.myapp.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class FieldTestEnumWithValueTest {

    @Test
    void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(FieldTestEnumWithValue.class);
        FieldTestEnumWithValue fieldTestEnumWithValue1 = getFieldTestEnumWithValueSample1();
        FieldTestEnumWithValue fieldTestEnumWithValue2 = new FieldTestEnumWithValue();
        assertThat(fieldTestEnumWithValue1).isNotEqualTo(fieldTestEnumWithValue2);

        fieldTestEnumWithValue2.setId(fieldTestEnumWithValue1.getId());
        assertThat(fieldTestEnumWithValue1).isEqualTo(fieldTestEnumWithValue2);

        fieldTestEnumWithValue2 = getFieldTestEnumWithValueSample2();
        assertThat(fieldTestEnumWithValue1).isNotEqualTo(fieldTestEnumWithValue2);
    }
}
