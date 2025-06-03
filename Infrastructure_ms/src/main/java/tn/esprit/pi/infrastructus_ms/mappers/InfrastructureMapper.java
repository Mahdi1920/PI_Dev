package tn.esprit.pi.infrastructus_ms.mappers;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import tn.esprit.pi.infrastructus_ms.entities.Infrastructure;
import tn.starter.shared.common.dto.InfrastructureDTO;
import tn.starter.shared.common.mappers.GenericMapper;

import java.util.List;

@Mapper(componentModel = "spring")
public interface InfrastructureMapper extends GenericMapper<InfrastructureDTO, Infrastructure> {

    @Override
    void updateEntityFromDto(InfrastructureDTO dto, @MappingTarget Infrastructure entity);
}