package tn.esprit.pi.sponsorms.mappers;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import tn.esprit.pi.sponsorms.entities.EventSponsorship;
import tn.starter.shared.common.dto.EventSponsorshipDTO;
import tn.starter.shared.common.mappers.GenericMapper;

@Mapper(componentModel = "spring")
public interface EventSponsorshipMapper extends GenericMapper<EventSponsorshipDTO, EventSponsorship> {
	//@Mapping(target = "id", ignore = true)
	void updateEntityFromDto(EventSponsorshipDTO dto, @MappingTarget EventSponsorship entity);
}
