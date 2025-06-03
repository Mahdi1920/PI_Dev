package tn.esprit.pi.eventms.mapper;

import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import tn.esprit.pi.eventms.entity.EventEntity;
import tn.starter.shared.common.dto.EventsDTO;
import tn.starter.shared.common.mappers.GenericMapper;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface EventMapper extends GenericMapper<EventsDTO, EventEntity> {
    @Mapping(target = "id", ignore = true)
    void updateEntityFromDto(EventsDTO dto, @MappingTarget EventEntity entity);
}
