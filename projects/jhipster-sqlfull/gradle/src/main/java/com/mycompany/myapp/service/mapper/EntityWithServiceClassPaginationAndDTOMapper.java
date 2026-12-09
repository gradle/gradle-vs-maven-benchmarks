package com.mycompany.myapp.service.mapper;

import com.mycompany.myapp.domain.EntityWithServiceClassPaginationAndDTO;
import com.mycompany.myapp.service.dto.EntityWithServiceClassPaginationAndDTODTO;
import org.mapstruct.*;

/**
 * Mapper for the entity {@link EntityWithServiceClassPaginationAndDTO} and its DTO {@link EntityWithServiceClassPaginationAndDTODTO}.
 */
@Mapper(componentModel = "spring")
public interface EntityWithServiceClassPaginationAndDTOMapper
    extends EntityMapper<EntityWithServiceClassPaginationAndDTODTO, EntityWithServiceClassPaginationAndDTO> {}
