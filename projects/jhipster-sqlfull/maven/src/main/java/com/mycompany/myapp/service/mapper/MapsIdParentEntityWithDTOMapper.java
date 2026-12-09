package com.mycompany.myapp.service.mapper;

import com.mycompany.myapp.domain.MapsIdParentEntityWithDTO;
import com.mycompany.myapp.service.dto.MapsIdParentEntityWithDTODTO;
import org.mapstruct.*;

/**
 * Mapper for the entity {@link MapsIdParentEntityWithDTO} and its DTO {@link MapsIdParentEntityWithDTODTO}.
 */
@Mapper(componentModel = "spring")
public interface MapsIdParentEntityWithDTOMapper extends EntityMapper<MapsIdParentEntityWithDTODTO, MapsIdParentEntityWithDTO> {}
