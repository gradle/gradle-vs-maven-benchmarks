package com.mycompany.myapp.service.mapper;

import com.mycompany.myapp.domain.MapsIdChildEntityWithDTO;
import com.mycompany.myapp.domain.MapsIdParentEntityWithDTO;
import com.mycompany.myapp.service.dto.MapsIdChildEntityWithDTODTO;
import com.mycompany.myapp.service.dto.MapsIdParentEntityWithDTODTO;
import org.mapstruct.*;

/**
 * Mapper for the entity {@link MapsIdChildEntityWithDTO} and its DTO {@link MapsIdChildEntityWithDTODTO}.
 */
@Mapper(componentModel = "spring")
public interface MapsIdChildEntityWithDTOMapper extends EntityMapper<MapsIdChildEntityWithDTODTO, MapsIdChildEntityWithDTO> {
    @Mapping(target = "mapsIdParentEntityWithDTO", source = "mapsIdParentEntityWithDTO", qualifiedByName = "mapsIdParentEntityWithDTOId")
    MapsIdChildEntityWithDTODTO toDto(MapsIdChildEntityWithDTO s);

    @Named("mapsIdParentEntityWithDTOId")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    MapsIdParentEntityWithDTODTO toDtoMapsIdParentEntityWithDTOId(MapsIdParentEntityWithDTO mapsIdParentEntityWithDTO);
}
