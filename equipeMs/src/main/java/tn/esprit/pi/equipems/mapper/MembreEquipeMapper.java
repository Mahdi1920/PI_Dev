package tn.esprit.pi.equipems.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import tn.esprit.pi.equipems.entity.MembreEquipeEntity;
import tn.starter.shared.common.dto.MembreEquipeDTO;
import tn.starter.shared.common.mappers.GenericMapper;


@Mapper(componentModel = "spring")
public interface MembreEquipeMapper extends GenericMapper<MembreEquipeDTO, MembreEquipeEntity> {
    @Mapping(target = "id", ignore = true)
    void updateEntityFromDto(MembreEquipeDTO dto, @MappingTarget MembreEquipeEntity entity);
}