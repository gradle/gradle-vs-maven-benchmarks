package com.mycompany.myapp.service.dto;

import static org.assertj.core.api.Assertions.assertThat;

import com.mycompany.myapp.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class TestMapstructDTOTest {

    @Test
    void dtoEqualsVerifier() throws Exception {
        TestUtil.equalsVerifier(TestMapstructDTO.class);
        TestMapstructDTO testMapstructDTO1 = new TestMapstructDTO();
        testMapstructDTO1.setId(1L);
        TestMapstructDTO testMapstructDTO2 = new TestMapstructDTO();
        assertThat(testMapstructDTO1).isNotEqualTo(testMapstructDTO2);
        testMapstructDTO2.setId(testMapstructDTO1.getId());
        assertThat(testMapstructDTO1).isEqualTo(testMapstructDTO2);
        testMapstructDTO2.setId(2L);
        assertThat(testMapstructDTO1).isNotEqualTo(testMapstructDTO2);
        testMapstructDTO1.setId(null);
        assertThat(testMapstructDTO1).isNotEqualTo(testMapstructDTO2);
    }
}
