package tn.esprit.pi.forumms.mappers;

import tn.esprit.pi.forumms.entities.Poste;
import tn.starter.shared.common.dto.PosteDTO;
import tn.starter.shared.common.mappers.GenericMapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface PosteMappers extends GenericMapper<PosteDTO, Poste> {
    @Mapping(target = "id", ignore = true)
    void updateEntityFromDto(PosteDTO dto, @MappingTarget Poste entity);
}
