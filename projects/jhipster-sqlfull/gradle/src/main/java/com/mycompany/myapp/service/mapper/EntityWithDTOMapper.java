package com.mycompany.myapp.service.mapper;

import com.mycompany.myapp.domain.EntityWithDTO;
import com.mycompany.myapp.service.dto.EntityWithDTODTO;
import org.mapstruct.*;

/**
 * Mapper for the entity {@link EntityWithDTO} and its DTO {@link EntityWithDTODTO}.
 */
@Mapper(componentModel = "spring")
public interface EntityWithDTOMapper extends EntityMapper<EntityWithDTODTO, EntityWithDTO> {}
