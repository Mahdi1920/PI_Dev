package tn.esprit.pi.sponsorms.mappers;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import tn.esprit.pi.sponsorms.entities.Event;
import tn.starter.shared.common.dto.EventDTO;
import tn.starter.shared.common.mappers.GenericMapper;

@Mapper(componentModel = "spring")
public interface EventMapper extends GenericMapper<EventDTO, Event> {
	//@Mapping(target = "id", ignore = true)
	void updateEntityFromDto(EventDTO dto, @MappingTarget Event entity);
}