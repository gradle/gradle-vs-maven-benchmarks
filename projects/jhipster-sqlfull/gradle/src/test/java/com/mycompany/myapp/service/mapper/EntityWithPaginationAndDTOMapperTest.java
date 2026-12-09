package com.mycompany.myapp.service.mapper;

import static com.mycompany.myapp.domain.EntityWithPaginationAndDTOAsserts.*;
import static com.mycompany.myapp.domain.EntityWithPaginationAndDTOTestSamples.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class EntityWithPaginationAndDTOMapperTest {

    private EntityWithPaginationAndDTOMapper entityWithPaginationAndDTOMapper;

    @BeforeEach
    void setUp() {
        entityWithPaginationAndDTOMapper = new EntityWithPaginationAndDTOMapperImpl();
    }

    @Test
    void shouldConvertToDtoAndBack() {
        var expected = getEntityWithPaginationAndDTOSample1();
        var actual = entityWithPaginationAndDTOMapper.toEntity(entityWithPaginationAndDTOMapper.toDto(expected));
        assertEntityWithPaginationAndDTOAllPropertiesEquals(expected, actual);
    }
}
