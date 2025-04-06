package tn.esprit.pi.forumms.mappers;
import tn.esprit.pi.forumms.entities.Commentaire;
import tn.starter.shared.common.dto.CommentaireDTO;
import tn.starter.shared.common.mappers.GenericMapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface CommentaireMappers extends GenericMapper<CommentaireDTO, Commentaire> {
    @Mapping(target = "id", ignore = true)
    void updateEntityFromDto(CommentaireDTO dto, @MappingTarget Commentaire entity);
}
