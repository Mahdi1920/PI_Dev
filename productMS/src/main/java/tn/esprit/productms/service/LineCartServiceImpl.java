package tn.esprit.productms.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import tn.esprit.productms.entity.Cart;
import tn.esprit.productms.entity.LineCart;
import tn.esprit.productms.entity.Produit;
import tn.esprit.productms.mapper.LineCartMapper;
import tn.esprit.productms.repository.CartRepository;
import tn.esprit.productms.repository.LineCartRepository; // Assuming this is the repository for LineCart
import tn.esprit.productms.repository.ProduitRepository;
import tn.starter.shared.common.dto.LineCartDTO;
import tn.starter.shared.jpa.services.IGenericServiceImpl;
@Service
@RequiredArgsConstructor
public class LineCartServiceImpl extends IGenericServiceImpl<LineCartDTO, LineCart, Long> implements LineCartService {

    private final ProduitRepository produitRepository;
    private final CartRepository cartRepository;
    private final LineCartRepository lineCartRepository;
    private final LineCartMapper lineCartMapper;

    @Override
    public LineCartDTO createLineCart(LineCartDTO dto) {
        // Convert DTO to entity
        LineCart lineCart = lineCartMapper.toEntity(dto);

        // Set produit and cart manually
        Produit produit = produitRepository.findById(dto.produitId())
                .orElseThrow(() -> new RuntimeException("Produit not found"));
        Cart cart = cartRepository.findById(dto.cartId())
                .orElseThrow(() -> new RuntimeException("Cart not found"));

        lineCart.setProduit(produit);
        lineCart.setCart(cart);

        // Save and return DTO
        LineCart saved = lineCartRepository.save(lineCart);
        return lineCartMapper.toDto(saved); // Ensure that toDto() correctly maps cartId and produitId
    }
}
