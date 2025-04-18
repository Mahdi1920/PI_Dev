package tn.esprit.productms.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import tn.esprit.productms.entity.LineCart;
import tn.starter.shared.common.dto.LineCartDTO;
import tn.starter.shared.common.mappers.GenericMapper;

@Mapper(componentModel = "spring")
public interface LineCartMapper extends GenericMapper<LineCartDTO, LineCart> {

    @Mapping(target = "id", ignore = true)
    void updateEntityFromDto(LineCartDTO dto, @MappingTarget LineCart entity);
}
