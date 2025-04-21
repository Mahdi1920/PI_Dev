package tn.esprit.pi.forumms.mappers;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import tn.esprit.pi.forumms.entities.Commentaire;
import tn.starter.shared.common.dto.CommentaireDTO;
import tn.starter.shared.common.mappers.GenericMapper;
@Mapper(componentModel = "spring")
public interface CommentaireMapper extends GenericMapper<CommentaireDTO, Commentaire> {
       // @Mapping(target = "id", ignore = true)
        void updateEntityFromDto(CommentaireDTO dto, @MappingTarget Commentaire entity);
    }

