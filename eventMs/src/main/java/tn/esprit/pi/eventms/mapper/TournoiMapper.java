package tn.esprit.pi.eventms.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import tn.esprit.pi.eventms.entity.EventEntity;
import tn.esprit.pi.eventms.entity.TournoiEntity;
import tn.starter.shared.common.dto.EventDTO;
import tn.starter.shared.common.dto.TournoiDTO;
import tn.starter.shared.common.mappers.GenericMapper;


@Mapper(componentModel = "spring")
public interface TournoiMapper extends GenericMapper<TournoiDTO, TournoiEntity> {
    @Mapping(target = "id", ignore = true)
    void updateEntityFromDto(TournoiDTO dto, @MappingTarget TournoiEntity entity);
}
