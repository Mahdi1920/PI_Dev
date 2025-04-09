package tn.esprit.pi.userms.mappers;

import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import tn.esprit.pi.userms.entities.User;
import tn.esprit.pi.shared.common.dto.UserDTO;
import tn.esprit.pi.shared.common.mappers.GenericMapper;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface UserMappers extends GenericMapper<UserDTO, User> {
	@Mapping(target = "id", ignore = true)
	void updateEntityFromDto(UserDTO dto, @MappingTarget User entity);
}
