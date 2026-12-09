package com.mycompany.myapp.service.mapper;

import static com.mycompany.myapp.domain.TestManyRelPaginDTOAsserts.*;
import static com.mycompany.myapp.domain.TestManyRelPaginDTOTestSamples.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class TestManyRelPaginDTOMapperTest {

    private TestManyRelPaginDTOMapper testManyRelPaginDTOMapper;

    @BeforeEach
    void setUp() {
        testManyRelPaginDTOMapper = new TestManyRelPaginDTOMapperImpl();
    }

    @Test
    void shouldConvertToDtoAndBack() {
        var expected = getTestManyRelPaginDTOSample1();
        var actual = testManyRelPaginDTOMapper.toEntity(testManyRelPaginDTOMapper.toDto(expected));
        assertTestManyRelPaginDTOAllPropertiesEquals(expected, actual);
    }
}
