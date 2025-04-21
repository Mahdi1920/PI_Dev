package tn.esprit.pi.forumms.mappers;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import tn.esprit.pi.forumms.entities.Poste;
import tn.starter.shared.common.dto.PosteDTO;
import tn.starter.shared.common.mappers.GenericMapper;
@Mapper(componentModel = "spring")
public interface PosteMapper extends GenericMapper<PosteDTO, Poste> {
   //@Mapping(target = "id", ignore = true)
    void updateEntityFromDto(PosteDTO dto, @MappingTarget Poste entity);
}