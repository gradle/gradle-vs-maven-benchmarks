package com.mycompany.myapp.service.mapper;

import static com.mycompany.myapp.domain.EntityWithServiceImplPaginationAndDTOAsserts.*;
import static com.mycompany.myapp.domain.EntityWithServiceImplPaginationAndDTOTestSamples.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class EntityWithServiceImplPaginationAndDTOMapperTest {

    private EntityWithServiceImplPaginationAndDTOMapper entityWithServiceImplPaginationAndDTOMapper;

    @BeforeEach
    void setUp() {
        entityWithServiceImplPaginationAndDTOMapper = new EntityWithServiceImplPaginationAndDTOMapperImpl();
    }

    @Test
    void shouldConvertToDtoAndBack() {
        var expected = getEntityWithServiceImplPaginationAndDTOSample1();
        var actual = entityWithServiceImplPaginationAndDTOMapper.toEntity(entityWithServiceImplPaginationAndDTOMapper.toDto(expected));
        assertEntityWithServiceImplPaginationAndDTOAllPropertiesEquals(expected, actual);
    }
}
