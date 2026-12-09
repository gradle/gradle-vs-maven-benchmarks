package com.mycompany.myapp.service.dto;

import static org.assertj.core.api.Assertions.assertThat;

import com.mycompany.myapp.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class TestManyRelPaginDTODTOTest {

    @Test
    void dtoEqualsVerifier() throws Exception {
        TestUtil.equalsVerifier(TestManyRelPaginDTODTO.class);
        TestManyRelPaginDTODTO testManyRelPaginDTODTO1 = new TestManyRelPaginDTODTO();
        testManyRelPaginDTODTO1.setId(1L);
        TestManyRelPaginDTODTO testManyRelPaginDTODTO2 = new TestManyRelPaginDTODTO();
        assertThat(testManyRelPaginDTODTO1).isNotEqualTo(testManyRelPaginDTODTO2);
        testManyRelPaginDTODTO2.setId(testManyRelPaginDTODTO1.getId());
        assertThat(testManyRelPaginDTODTO1).isEqualTo(testManyRelPaginDTODTO2);
        testManyRelPaginDTODTO2.setId(2L);
        assertThat(testManyRelPaginDTODTO1).isNotEqualTo(testManyRelPaginDTODTO2);
        testManyRelPaginDTODTO1.setId(null);
        assertThat(testManyRelPaginDTODTO1).isNotEqualTo(testManyRelPaginDTODTO2);
    }
}
