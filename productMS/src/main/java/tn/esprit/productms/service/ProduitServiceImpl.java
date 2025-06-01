package tn.esprit.productms.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import tn.esprit.productms.entity.Produit;
import tn.esprit.productms.mapper.ProduitMapper;
import tn.esprit.productms.repository.ProduitRepository;
import tn.starter.shared.common.dto.ProduitDTO;
import tn.starter.shared.jpa.services.IGenericServiceImpl;

@Service
@RequiredArgsConstructor
public class ProduitServiceImpl extends IGenericServiceImpl<ProduitDTO,Produit,Long> implements IProduitService {

}
