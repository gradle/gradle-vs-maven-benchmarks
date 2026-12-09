package com.mycompany.myapp.service.mapper;

import static com.mycompany.myapp.domain.JpaFilteringRelationshipAsserts.*;
import static com.mycompany.myapp.domain.JpaFilteringRelationshipTestSamples.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class JpaFilteringRelationshipMapperTest {

    private JpaFilteringRelationshipMapper jpaFilteringRelationshipMapper;

    @BeforeEach
    void setUp() {
        jpaFilteringRelationshipMapper = new JpaFilteringRelationshipMapperImpl();
    }

    @Test
    void shouldConvertToDtoAndBack() {
        var expected = getJpaFilteringRelationshipSample1();
        var actual = jpaFilteringRelationshipMapper.toEntity(jpaFilteringRelationshipMapper.toDto(expected));
        assertJpaFilteringRelationshipAllPropertiesEquals(expected, actual);
    }
}
