package com.mycompany.myapp.service.mapper;

import com.mycompany.myapp.domain.EntityWithPaginationAndDTO;
import com.mycompany.myapp.service.dto.EntityWithPaginationAndDTODTO;
import org.mapstruct.*;

/**
 * Mapper for the entity {@link EntityWithPaginationAndDTO} and its DTO {@link EntityWithPaginationAndDTODTO}.
 */
@Mapper(componentModel = "spring")
public interface EntityWithPaginationAndDTOMapper extends EntityMapper<EntityWithPaginationAndDTODTO, EntityWithPaginationAndDTO> {}
