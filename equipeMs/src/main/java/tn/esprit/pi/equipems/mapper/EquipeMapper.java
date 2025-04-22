package tn.esprit.pi.equipems.mapper;
import org.mapstruct.MappingTarget;
import tn.esprit.pi.equipems.entity.EquipeEntity;
import tn.starter.shared.common.dto.EquipeDTO;
import org.mapstruct.Mapping;

import tn.starter.shared.common.mappers.GenericMapper;
import org.mapstruct.Mapper;


@Mapper(componentModel = "spring")
public interface EquipeMapper extends GenericMapper<EquipeDTO, EquipeEntity>  {
    @Mapping(target = "id", ignore = true)
    void updateEntityFromDto(EquipeDTO dto, @MappingTarget EquipeEntity entity);

}