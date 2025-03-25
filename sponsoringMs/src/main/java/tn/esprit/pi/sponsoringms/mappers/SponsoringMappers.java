package tn.esprit.pi.sponsoringms.mappers;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import tn.esprit.pi.sponsoringms.entities.Sponsoring;
import tn.starter.shared.common.dto.SponsoringDTO;
import tn.starter.shared.common.mappers.GenericMapper;

@Mapper(componentModel = "spring")
public interface SponsoringMappers extends GenericMapper<SponsoringDTO,String> {
	@Mapping(target = "id", ignore = true) // Prevent overwriting the ID
	void updateEntityFromDto(SponsoringDTO dto, @MappingTarget Sponsoring entity);
}
