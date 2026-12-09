package com.mycompany.myapp.service.mapper;

import com.mycompany.myapp.domain.JpaFilteringOtherSide;
import com.mycompany.myapp.domain.JpaFilteringRelationship;
import com.mycompany.myapp.service.dto.JpaFilteringOtherSideDTO;
import com.mycompany.myapp.service.dto.JpaFilteringRelationshipDTO;
import java.util.Set;
import java.util.stream.Collectors;
import org.mapstruct.*;

/**
 * Mapper for the entity {@link JpaFilteringRelationship} and its DTO {@link JpaFilteringRelationshipDTO}.
 */
@Mapper(componentModel = "spring")
public interface JpaFilteringRelationshipMapper extends EntityMapper<JpaFilteringRelationshipDTO, JpaFilteringRelationship> {
    @Mapping(target = "requiredOneToOne", source = "requiredOneToOne", qualifiedByName = "jpaFilteringOtherSideId")
    @Mapping(target = "oneToOne", source = "oneToOne", qualifiedByName = "jpaFilteringOtherSideId")
    @Mapping(target = "requiredManyToOne", source = "requiredManyToOne", qualifiedByName = "jpaFilteringOtherSideId")
    @Mapping(target = "manyToOne", source = "manyToOne", qualifiedByName = "jpaFilteringOtherSideId")
    @Mapping(target = "requiredManyToManies", source = "requiredManyToManies", qualifiedByName = "jpaFilteringOtherSideIdSet")
    @Mapping(target = "manyToManies", source = "manyToManies", qualifiedByName = "jpaFilteringOtherSideIdSet")
    JpaFilteringRelationshipDTO toDto(JpaFilteringRelationship s);

    @Mapping(target = "removeRequiredManyToMany", ignore = true)
    @Mapping(target = "removeManyToMany", ignore = true)
    JpaFilteringRelationship toEntity(JpaFilteringRelationshipDTO jpaFilteringRelationshipDTO);

    @Named("jpaFilteringOtherSideId")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    JpaFilteringOtherSideDTO toDtoJpaFilteringOtherSideId(JpaFilteringOtherSide jpaFilteringOtherSide);

    @Named("jpaFilteringOtherSideIdSet")
    default Set<JpaFilteringOtherSideDTO> toDtoJpaFilteringOtherSideIdSet(Set<JpaFilteringOtherSide> jpaFilteringOtherSide) {
        return jpaFilteringOtherSide.stream().map(this::toDtoJpaFilteringOtherSideId).collect(Collectors.toSet());
    }
}
