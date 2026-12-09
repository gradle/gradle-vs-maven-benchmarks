package com.mycompany.myapp.service.mapper;

import static com.mycompany.myapp.domain.JpaFilteringOtherSideAsserts.*;
import static com.mycompany.myapp.domain.JpaFilteringOtherSideTestSamples.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class JpaFilteringOtherSideMapperTest {

    private JpaFilteringOtherSideMapper jpaFilteringOtherSideMapper;

    @BeforeEach
    void setUp() {
        jpaFilteringOtherSideMapper = new JpaFilteringOtherSideMapperImpl();
    }

    @Test
    void shouldConvertToDtoAndBack() {
        var expected = getJpaFilteringOtherSideSample1();
        var actual = jpaFilteringOtherSideMapper.toEntity(jpaFilteringOtherSideMapper.toDto(expected));
        assertJpaFilteringOtherSideAllPropertiesEquals(expected, actual);
    }
}
