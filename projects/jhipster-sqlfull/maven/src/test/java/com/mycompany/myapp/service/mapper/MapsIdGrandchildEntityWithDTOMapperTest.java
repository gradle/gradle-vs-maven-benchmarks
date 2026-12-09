package com.mycompany.myapp.service.mapper;

import static com.mycompany.myapp.domain.MapsIdGrandchildEntityWithDTOAsserts.*;
import static com.mycompany.myapp.domain.MapsIdGrandchildEntityWithDTOTestSamples.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class MapsIdGrandchildEntityWithDTOMapperTest {

    private MapsIdGrandchildEntityWithDTOMapper mapsIdGrandchildEntityWithDTOMapper;

    @BeforeEach
    void setUp() {
        mapsIdGrandchildEntityWithDTOMapper = new MapsIdGrandchildEntityWithDTOMapperImpl();
    }

    @Test
    void shouldConvertToDtoAndBack() {
        var expected = getMapsIdGrandchildEntityWithDTOSample1();
        var actual = mapsIdGrandchildEntityWithDTOMapper.toEntity(mapsIdGrandchildEntityWithDTOMapper.toDto(expected));
        assertMapsIdGrandchildEntityWithDTOAllPropertiesEquals(expected, actual);
    }
}
