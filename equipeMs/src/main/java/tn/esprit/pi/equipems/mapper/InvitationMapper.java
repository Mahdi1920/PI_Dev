package tn.esprit.pi.equipems.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import tn.esprit.pi.equipems.entity.InvitationEntity;
import tn.starter.shared.common.dto.InvitationDTO;
import tn.starter.shared.common.mappers.GenericMapper;



@Mapper(componentModel = "spring")
public interface InvitationMapper extends GenericMapper<InvitationDTO, InvitationEntity> {
    @Mapping(target = "id", ignore = true)
    void updateEntityFromDto(InvitationDTO dto, @MappingTarget InvitationEntity entity);
}