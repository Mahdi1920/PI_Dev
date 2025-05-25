package tn.esprit.pi.infrastructus_ms.mappers;

import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;
import tn.esprit.pi.infrastructus_ms.entities.Abonnement;
import tn.starter.shared.common.dto.AbonnementDTO;
import tn.starter.shared.common.mappers.GenericMapper;

@Mapper(componentModel = "spring")
public interface AbonnementMapper extends GenericMapper<AbonnementDTO, Abonnement> {
    @Override
    AbonnementDTO toDto(Abonnement entity);

    @Override
    Abonnement toEntity(AbonnementDTO dto);

    @Override
    void updateEntityFromDto(AbonnementDTO dto, @MappingTarget Abonnement entity);
}