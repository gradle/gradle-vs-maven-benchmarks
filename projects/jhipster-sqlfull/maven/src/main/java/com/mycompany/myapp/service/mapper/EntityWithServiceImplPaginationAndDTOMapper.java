package com.mycompany.myapp.service.mapper;

import com.mycompany.myapp.domain.EntityWithServiceImplPaginationAndDTO;
import com.mycompany.myapp.service.dto.EntityWithServiceImplPaginationAndDTODTO;
import org.mapstruct.*;

/**
 * Mapper for the entity {@link EntityWithServiceImplPaginationAndDTO} and its DTO {@link EntityWithServiceImplPaginationAndDTODTO}.
 */
@Mapper(componentModel = "spring")
public interface EntityWithServiceImplPaginationAndDTOMapper
    extends EntityMapper<EntityWithServiceImplPaginationAndDTODTO, EntityWithServiceImplPaginationAndDTO> {}
