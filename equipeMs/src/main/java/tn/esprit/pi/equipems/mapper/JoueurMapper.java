package tn.esprit.pi.equipems.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import tn.esprit.pi.equipems.entity.JoueurEntity;
import tn.starter.shared.common.dto.JoueurDTO;
import tn.starter.shared.common.mappers.GenericMapper;


@Mapper(componentModel = "spring")
public interface JoueurMapper extends GenericMapper<JoueurDTO, JoueurEntity> {
    @Mapping(target = "id", ignore = true)
    void updateEntityFromDto(JoueurDTO dto, @MappingTarget JoueurEntity entity);
}