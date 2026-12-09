package com.mycompany.myapp.service.mapper;

import com.mycompany.myapp.domain.MapsIdChildEntityWithDTO;
import com.mycompany.myapp.domain.MapsIdGrandchildEntityWithDTO;
import com.mycompany.myapp.service.dto.MapsIdChildEntityWithDTODTO;
import com.mycompany.myapp.service.dto.MapsIdGrandchildEntityWithDTODTO;
import org.mapstruct.*;

/**
 * Mapper for the entity {@link MapsIdGrandchildEntityWithDTO} and its DTO {@link MapsIdGrandchildEntityWithDTODTO}.
 */
@Mapper(componentModel = "spring")
public interface MapsIdGrandchildEntityWithDTOMapper extends EntityMapper<MapsIdGrandchildEntityWithDTODTO, MapsIdGrandchildEntityWithDTO> {
    @Mapping(target = "mapsIdChildEntityWithDTO", source = "mapsIdChildEntityWithDTO", qualifiedByName = "mapsIdChildEntityWithDTOId")
    MapsIdGrandchildEntityWithDTODTO toDto(MapsIdGrandchildEntityWithDTO s);

    @Named("mapsIdChildEntityWithDTOId")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    MapsIdChildEntityWithDTODTO toDtoMapsIdChildEntityWithDTOId(MapsIdChildEntityWithDTO mapsIdChildEntityWithDTO);
}
