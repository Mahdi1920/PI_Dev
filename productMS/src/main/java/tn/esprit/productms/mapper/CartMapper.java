package tn.esprit.productms.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import tn.esprit.productms.entity.Cart;
import tn.starter.shared.common.dto.CartDTO;
import tn.starter.shared.common.mappers.GenericMapper;

@Mapper(componentModel = "spring", uses = LineCartMapper.class)
public interface CartMapper extends GenericMapper<CartDTO, Cart> {

    @Mapping(target = "id", ignore = true)
    void updateEntityFromDto(CartDTO dto, @MappingTarget Cart entity);
}
