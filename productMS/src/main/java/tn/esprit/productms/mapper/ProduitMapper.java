package tn.esprit.productms.mapper;

import tn.esprit.productms.entity.Produit;
import tn.starter.shared.common.dto.ProduitDTO;
import tn.starter.shared.common.mappers.GenericMapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import org.mapstruct.Mapper;
@Mapper(componentModel = "spring")

public interface ProduitMapper extends GenericMapper<ProduitDTO, Produit> {
    @Mapping(target = "id", ignore = true)
    void updateEntityFromDto(ProduitDTO dto, @MappingTarget Produit entity);
}
