package tn.esprit.pi.infrastructus_ms.mappers;

import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import tn.esprit.pi.infrastructus_ms.entities.Abonnement;
import tn.starter.shared.common.dto.AbonnementDTO;
import tn.starter.shared.common.mappers.GenericMapper;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface AbonnementMappers extends GenericMapper<AbonnementDTO, Abonnement> {
    @Mapping(target = "id", ignore = true)
    void updateEntityFromDto(AbonnementDTO dto, @MappingTarget Abonnement entity);
}

