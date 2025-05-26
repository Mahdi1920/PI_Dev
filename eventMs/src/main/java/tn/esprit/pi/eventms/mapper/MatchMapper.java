package tn.esprit.pi.eventms.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import tn.esprit.pi.eventms.entity.MatchEntity;
import tn.esprit.pi.eventms.entity.TournoiEntity;
import tn.starter.shared.common.dto.MatchDTO;
import tn.starter.shared.common.dto.TournoiDTO;
import tn.starter.shared.common.mappers.GenericMapper;


@Mapper(componentModel = "spring")
public interface MatchMapper extends GenericMapper<MatchDTO, MatchEntity> {

    @Mapping(target = "id", ignore = true)
    void updateEntityFromDto(MatchDTO dto, @MappingTarget MatchEntity entity);
}
