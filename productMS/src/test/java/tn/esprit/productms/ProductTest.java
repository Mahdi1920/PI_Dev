package tn.esprit.productms;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import tn.esprit.productms.service.IProduitService;
import tn.starter.shared.common.dto.ProduitDTO;
import tn.starter.shared.common.enums.Category;

import java.util.Arrays;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

public class ProductTest {

    private IProduitService produitService;

    @BeforeEach
    void setUp() {
        produitService = Mockito.mock(IProduitService.class);
    }

    @Test
    void testCreateProduit() {
        ProduitDTO input = new ProduitDTO(null, "Produit1", 100.0, "Description", 10, Category.ELECTRONICS);
        ProduitDTO saved = new ProduitDTO(1L, "Produit1", 100.0, "Description", 10, Category.ELECTRONICS);

        when(produitService.add(input)).thenReturn(saved);

        ProduitDTO result = produitService.add(input);

        assertNotNull(result);
        assertEquals(1L, result.id());
        assertEquals("Produit1", result.nom());
        verify(produitService, times(1)).add(input);
    }

    @Test
    void testFindById() {
        ProduitDTO produit = new ProduitDTO(1L, "Produit1", 100.0, "Description", 10, Category.ELECTRONICS);

        when(produitService.retrieveById(1L)).thenReturn(produit);

        ProduitDTO result = produitService.retrieveById(1L);

        assertNotNull(result);
        assertEquals("Produit1", result.nom());
        verify(produitService, times(1)).retrieveById(1L);
    }

    @Test
    void testFindAll() {
        ProduitDTO produit1 = new ProduitDTO(1L, "Produit1", 100.0, "Description", 10, Category.ELECTRONICS);
        ProduitDTO produit2 = new ProduitDTO(2L, "Produit2", 200.0, "Description2", 5, Category.FASHION);

        List<ProduitDTO> produits = Arrays.asList(produit1, produit2);

        when(produitService.retrieveAll()).thenReturn(produits);

        List<ProduitDTO> result = produitService.retrieveAll();

        assertEquals(2, result.size());
        verify(produitService, times(1)).retrieveAll();
    }

    @Test
    void testUpdateProduit() {
        ProduitDTO updated = new ProduitDTO(1L, "Produit1 Updated", 150.0, "Updated Desc", 8, Category.ELECTRONICS);

        when(produitService.update(updated)).thenReturn(updated);

        ProduitDTO result = produitService.update(updated);

        assertNotNull(result);
        assertEquals("Produit1 Updated", result.nom());
        verify(produitService, times(1)).update(updated);
    }

    @Test
    void testDeleteProduit() {
        doNothing().when(produitService).delete(1L);

        produitService.delete(1L);

        verify(produitService, times(1)).delete(1L);
    }
}
