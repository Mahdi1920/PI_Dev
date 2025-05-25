package tn.esprit.reclamationms.mappers;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import tn.esprit.reclamationms.entities.Reclamation;
import tn.starter.shared.common.dto.ReclamationDTO;
import tn.starter.shared.common.mappers.GenericMapper;
@Mapper(componentModel = "spring")

public interface ReclamationMapper extends GenericMapper<ReclamationDTO,Reclamation> {
    @Mapping(target = "id", ignore = true)
    void updateEntityFromDto(ReclamationDTO dto, @MappingTarget Reclamation entity);
}
