package com.mycompany.myapp.service.mapper;

import com.mycompany.myapp.domain.JpaFilteringOtherSide;
import com.mycompany.myapp.domain.JpaFilteringRelationship;
import com.mycompany.myapp.service.dto.JpaFilteringOtherSideDTO;
import com.mycompany.myapp.service.dto.JpaFilteringRelationshipDTO;
import java.util.Set;
import java.util.stream.Collectors;
import org.mapstruct.*;

/**
 * Mapper for the entity {@link JpaFilteringOtherSide} and its DTO {@link JpaFilteringOtherSideDTO}.
 */
@Mapper(componentModel = "spring")
public interface JpaFilteringOtherSideMapper extends EntityMapper<JpaFilteringOtherSideDTO, JpaFilteringOtherSide> {
    @Mapping(target = "oneToManyOtherSide", source = "oneToManyOtherSide", qualifiedByName = "jpaFilteringRelationshipId")
    @Mapping(
        target = "requiredManyToManyOtherSides",
        source = "requiredManyToManyOtherSides",
        qualifiedByName = "jpaFilteringRelationshipIdSet"
    )
    @Mapping(target = "manyToManyOtherSides", source = "manyToManyOtherSides", qualifiedByName = "jpaFilteringRelationshipIdSet")
    JpaFilteringOtherSideDTO toDto(JpaFilteringOtherSide s);

    @Mapping(target = "requiredManyToManyOtherSides", ignore = true)
    @Mapping(target = "removeRequiredManyToManyOtherSide", ignore = true)
    @Mapping(target = "manyToManyOtherSides", ignore = true)
    @Mapping(target = "removeManyToManyOtherSide", ignore = true)
    JpaFilteringOtherSide toEntity(JpaFilteringOtherSideDTO jpaFilteringOtherSideDTO);

    @Named("jpaFilteringRelationshipId")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    JpaFilteringRelationshipDTO toDtoJpaFilteringRelationshipId(JpaFilteringRelationship jpaFilteringRelationship);

    @Named("jpaFilteringRelationshipIdSet")
    default Set<JpaFilteringRelationshipDTO> toDtoJpaFilteringRelationshipIdSet(Set<JpaFilteringRelationship> jpaFilteringRelationship) {
        return jpaFilteringRelationship.stream().map(this::toDtoJpaFilteringRelationshipId).collect(Collectors.toSet());
    }
}
