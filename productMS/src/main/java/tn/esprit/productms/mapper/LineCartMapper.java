package tn.esprit.productms.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import tn.esprit.productms.entity.LineCart;
import tn.esprit.productms.repository.CartRepository;
import tn.esprit.productms.repository.ProduitRepository;
import tn.starter.shared.common.dto.LineCartDTO;
import tn.starter.shared.common.mappers.GenericMapper;

@Mapper(componentModel = "spring")
public interface LineCartMapper extends GenericMapper<LineCartDTO, LineCart> {

    @Mapping(target = "produitId", source = "produit.id")
    @Mapping(target = "cartId", source = "cart.id")
    LineCartDTO toDto(LineCart source);

    @Mapping(target = "produit", ignore = true)
    @Mapping(target = "cart", ignore = true)
    LineCart toEntity(LineCartDTO dto);

    void updateEntityFromDto(LineCartDTO dto, @MappingTarget LineCart entity);
}
