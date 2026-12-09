package com.mycompany.myapp.service.mapper;

import com.mycompany.myapp.domain.FieldTestMapstructAndServiceClassEntity;
import com.mycompany.myapp.service.dto.FieldTestMapstructAndServiceClassEntityDTO;
import org.mapstruct.*;

/**
 * Mapper for the entity {@link FieldTestMapstructAndServiceClassEntity} and its DTO {@link FieldTestMapstructAndServiceClassEntityDTO}.
 */
@Mapper(componentModel = "spring")
public interface FieldTestMapstructAndServiceClassEntityMapper
    extends EntityMapper<FieldTestMapstructAndServiceClassEntityDTO, FieldTestMapstructAndServiceClassEntity> {}
