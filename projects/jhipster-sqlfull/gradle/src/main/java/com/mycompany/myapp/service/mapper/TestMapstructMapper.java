package com.mycompany.myapp.service.mapper;

import com.mycompany.myapp.domain.TestManyRelPaginDTO;
import com.mycompany.myapp.domain.TestMapstruct;
import com.mycompany.myapp.domain.User;
import com.mycompany.myapp.service.dto.TestManyRelPaginDTODTO;
import com.mycompany.myapp.service.dto.TestMapstructDTO;
import com.mycompany.myapp.service.dto.UserDTO;
import java.util.Set;
import java.util.stream.Collectors;
import org.mapstruct.*;

/**
 * Mapper for the entity {@link TestMapstruct} and its DTO {@link TestMapstructDTO}.
 */
@Mapper(componentModel = "spring")
public interface TestMapstructMapper extends EntityMapper<TestMapstructDTO, TestMapstruct> {
    @Mapping(target = "testMapstructOwnerOneToOne", source = "testMapstructOwnerOneToOne", qualifiedByName = "testManyRelPaginDTOId")
    @Mapping(
        target = "testMapstructOwnerManyToManies",
        source = "testMapstructOwnerManyToManies",
        qualifiedByName = "testManyRelPaginDTOIdSet"
    )
    @Mapping(target = "testMapstructOwnerManyToOne", source = "testMapstructOwnerManyToOne", qualifiedByName = "testManyRelPaginDTOId")
    @Mapping(
        target = "testMapstructBackManyToManies",
        source = "testMapstructBackManyToManies",
        qualifiedByName = "testManyRelPaginDTOIdSet"
    )
    @Mapping(target = "userManyToOne", source = "userManyToOne", qualifiedByName = "userLogin")
    @Mapping(target = "userManyToManies", source = "userManyToManies", qualifiedByName = "userLoginSet")
    @Mapping(target = "userOneToOne", source = "userOneToOne", qualifiedByName = "userLogin")
    TestMapstructDTO toDto(TestMapstruct s);

    @Mapping(target = "removeTestMapstructOwnerManyToMany", ignore = true)
    @Mapping(target = "testMapstructBackManyToManies", ignore = true)
    @Mapping(target = "removeTestMapstructBackManyToMany", ignore = true)
    @Mapping(target = "removeUserManyToMany", ignore = true)
    TestMapstruct toEntity(TestMapstructDTO testMapstructDTO);

    @Named("testManyRelPaginDTOId")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    TestManyRelPaginDTODTO toDtoTestManyRelPaginDTOId(TestManyRelPaginDTO testManyRelPaginDTO);

    @Named("testManyRelPaginDTOIdSet")
    default Set<TestManyRelPaginDTODTO> toDtoTestManyRelPaginDTOIdSet(Set<TestManyRelPaginDTO> testManyRelPaginDTO) {
        return testManyRelPaginDTO.stream().map(this::toDtoTestManyRelPaginDTOId).collect(Collectors.toSet());
    }

    @Named("userLogin")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    @Mapping(target = "login", source = "login")
    UserDTO toDtoUserLogin(User user);

    @Named("userLoginSet")
    default Set<UserDTO> toDtoUserLoginSet(Set<User> user) {
        return user.stream().map(this::toDtoUserLogin).collect(Collectors.toSet());
    }
}
