package tn.esprit.pi.sponsoringms.mappers;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import tn.esprit.pi.sponsoringms.entities.Sponsoring;
import tn.starter.shared.common.dto.SponsoringDTO;
import tn.starter.shared.common.mappers.GenericMapper;

@Mapper(componentModel = "spring")
public interface SponsoringMappers extends GenericMapper<SponsoringDTO, Sponsoring> {
	@Mapping(target = "id", ignore = true)
	void updateEntityFromDto(SponsoringDTO dto, @MappingTarget Sponsoring entity);
}