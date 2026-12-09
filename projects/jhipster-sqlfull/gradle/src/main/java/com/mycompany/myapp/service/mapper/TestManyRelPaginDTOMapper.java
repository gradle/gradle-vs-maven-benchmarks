package com.mycompany.myapp.service.mapper;

import com.mycompany.myapp.domain.TestManyRelPaginDTO;
import com.mycompany.myapp.domain.TestMapstruct;
import com.mycompany.myapp.service.dto.TestManyRelPaginDTODTO;
import com.mycompany.myapp.service.dto.TestMapstructDTO;
import java.util.Set;
import java.util.stream.Collectors;
import org.mapstruct.*;

/**
 * Mapper for the entity {@link TestManyRelPaginDTO} and its DTO {@link TestManyRelPaginDTODTO}.
 */
@Mapper(componentModel = "spring")
public interface TestManyRelPaginDTOMapper extends EntityMapper<TestManyRelPaginDTODTO, TestManyRelPaginDTO> {
    @Mapping(
        target = "backTestMapstructOwnerManyToManies",
        source = "backTestMapstructOwnerManyToManies",
        qualifiedByName = "testMapstructIdSet"
    )
    @Mapping(target = "backTestMapstructBackOneToOne", source = "backTestMapstructBackOneToOne", qualifiedByName = "testMapstructId")
    @Mapping(
        target = "backTestMapstructBackManyToManies",
        source = "backTestMapstructBackManyToManies",
        qualifiedByName = "testMapstructIdSet"
    )
    @Mapping(target = "backTestMapstructBackManyToOne", source = "backTestMapstructBackManyToOne", qualifiedByName = "testMapstructId")
    TestManyRelPaginDTODTO toDto(TestManyRelPaginDTO s);

    @Mapping(target = "backTestMapstructOwnerManyToManies", ignore = true)
    @Mapping(target = "removeBackTestMapstructOwnerManyToMany", ignore = true)
    @Mapping(target = "removeBackTestMapstructBackManyToMany", ignore = true)
    TestManyRelPaginDTO toEntity(TestManyRelPaginDTODTO testManyRelPaginDTODTO);

    @Named("testMapstructId")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    TestMapstructDTO toDtoTestMapstructId(TestMapstruct testMapstruct);

    @Named("testMapstructIdSet")
    default Set<TestMapstructDTO> toDtoTestMapstructIdSet(Set<TestMapstruct> testMapstruct) {
        return testMapstruct.stream().map(this::toDtoTestMapstructId).collect(Collectors.toSet());
    }
}
