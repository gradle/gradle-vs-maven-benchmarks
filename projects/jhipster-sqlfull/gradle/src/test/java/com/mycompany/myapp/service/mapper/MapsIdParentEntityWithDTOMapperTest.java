package com.mycompany.myapp.service.mapper;

import static com.mycompany.myapp.domain.MapsIdParentEntityWithDTOAsserts.*;
import static com.mycompany.myapp.domain.MapsIdParentEntityWithDTOTestSamples.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class MapsIdParentEntityWithDTOMapperTest {

    private MapsIdParentEntityWithDTOMapper mapsIdParentEntityWithDTOMapper;

    @BeforeEach
    void setUp() {
        mapsIdParentEntityWithDTOMapper = new MapsIdParentEntityWithDTOMapperImpl();
    }

    @Test
    void shouldConvertToDtoAndBack() {
        var expected = getMapsIdParentEntityWithDTOSample1();
        var actual = mapsIdParentEntityWithDTOMapper.toEntity(mapsIdParentEntityWithDTOMapper.toDto(expected));
        assertMapsIdParentEntityWithDTOAllPropertiesEquals(expected, actual);
    }
}
