package com.mycompany.myapp.service.mapper;

import com.mycompany.myapp.domain.EntityWithServiceImplAndDTO;
import com.mycompany.myapp.service.dto.EntityWithServiceImplAndDTODTO;
import org.mapstruct.*;

/**
 * Mapper for the entity {@link EntityWithServiceImplAndDTO} and its DTO {@link EntityWithServiceImplAndDTODTO}.
 */
@Mapper(componentModel = "spring")
public interface EntityWithServiceImplAndDTOMapper extends EntityMapper<EntityWithServiceImplAndDTODTO, EntityWithServiceImplAndDTO> {}
