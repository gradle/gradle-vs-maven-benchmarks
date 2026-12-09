package com.mycompany.myapp.service.mapper;

import static com.mycompany.myapp.domain.TestMapstructAsserts.*;
import static com.mycompany.myapp.domain.TestMapstructTestSamples.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class TestMapstructMapperTest {

    private TestMapstructMapper testMapstructMapper;

    @BeforeEach
    void setUp() {
        testMapstructMapper = new TestMapstructMapperImpl();
    }

    @Test
    void shouldConvertToDtoAndBack() {
        var expected = getTestMapstructSample1();
        var actual = testMapstructMapper.toEntity(testMapstructMapper.toDto(expected));
        assertTestMapstructAllPropertiesEquals(expected, actual);
    }
}
