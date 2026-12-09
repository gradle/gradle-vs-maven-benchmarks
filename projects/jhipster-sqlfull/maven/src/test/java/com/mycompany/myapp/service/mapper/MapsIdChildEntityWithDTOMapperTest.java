package com.mycompany.myapp.service.mapper;

import static com.mycompany.myapp.domain.MapsIdChildEntityWithDTOAsserts.*;
import static com.mycompany.myapp.domain.MapsIdChildEntityWithDTOTestSamples.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class MapsIdChildEntityWithDTOMapperTest {

    private MapsIdChildEntityWithDTOMapper mapsIdChildEntityWithDTOMapper;

    @BeforeEach
    void setUp() {
        mapsIdChildEntityWithDTOMapper = new MapsIdChildEntityWithDTOMapperImpl();
    }

    @Test
    void shouldConvertToDtoAndBack() {
        var expected = getMapsIdChildEntityWithDTOSample1();
        var actual = mapsIdChildEntityWithDTOMapper.toEntity(mapsIdChildEntityWithDTOMapper.toDto(expected));
        assertMapsIdChildEntityWithDTOAllPropertiesEquals(expected, actual);
    }
}
