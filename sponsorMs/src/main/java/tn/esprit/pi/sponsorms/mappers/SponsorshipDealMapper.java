package tn.esprit.pi.sponsorms.mappers;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import tn.esprit.pi.sponsorms.entities.SponsorshipDeal;
import tn.starter.shared.common.dto.SponsorshipDealDTO;
import tn.starter.shared.common.mappers.GenericMapper;

@Mapper(componentModel = "spring")
public interface SponsorshipDealMapper extends GenericMapper<SponsorshipDealDTO, SponsorshipDeal> {
	//@Mapping(target = "id", ignore = true)
	void updateEntityFromDto(SponsorshipDealDTO dto, @MappingTarget SponsorshipDeal entity);
}
