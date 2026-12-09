package com.mycompany.myapp.service.mapper;

import com.mycompany.myapp.domain.MapsIdUserProfileWithDTO;
import com.mycompany.myapp.domain.User;
import com.mycompany.myapp.service.dto.MapsIdUserProfileWithDTODTO;
import com.mycompany.myapp.service.dto.UserDTO;
import org.mapstruct.*;

/**
 * Mapper for the entity {@link MapsIdUserProfileWithDTO} and its DTO {@link MapsIdUserProfileWithDTODTO}.
 */
@Mapper(componentModel = "spring")
public interface MapsIdUserProfileWithDTOMapper extends EntityMapper<MapsIdUserProfileWithDTODTO, MapsIdUserProfileWithDTO> {
    @Mapping(target = "user", source = "user", qualifiedByName = "userLogin")
    MapsIdUserProfileWithDTODTO toDto(MapsIdUserProfileWithDTO s);

    @Named("userLogin")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    @Mapping(target = "login", source = "login")
    UserDTO toDtoUserLogin(User user);
}
