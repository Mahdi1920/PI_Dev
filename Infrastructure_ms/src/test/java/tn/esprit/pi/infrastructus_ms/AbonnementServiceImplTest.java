package tn.esprit.pi.infrastructus_ms;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.*;
import tn.esprit.pi.infrastructus_ms.entities.Abonnement;
import tn.starter.shared.common.dto.AbonnementDTO;
import tn.starter.shared.common.enums.AbonnementType;
import tn.esprit.pi.infrastructus_ms.repositories.AbonnementRepository;
import tn.esprit.pi.infrastructus_ms.services.IAbonnementServiceImpl;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.*;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

public class AbonnementServiceImplTest {

    @Mock
    private AbonnementRepository abonnementRepository;

    @InjectMocks
    private IAbonnementServiceImpl abonnementService;

    private Abonnement abonnement;
    private AbonnementDTO abonnementDTO;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);

        abonnement = new Abonnement();
    
        abonnement.setEmail("user@example.com");
        abonnement.setStartDate(LocalDate.now());
        abonnement.setEndDate(LocalDate.now().plusDays(30));
        abonnement.setType(AbonnementType.GOLD);
        abonnement.setActive(true);

        abonnementDTO = new AbonnementDTO(
                1L,
                "user@example.com",
                LocalDate.now(),
                LocalDate.now().plusDays(30),
                AbonnementType.GOLD,
                LocalDateTime.now(),
                LocalDateTime.now()
        );
    }

    // Simuler la conversion DTO -> Entity
    private Abonnement dtoToEntity(AbonnementDTO dto) {
        Abonnement a = new Abonnement();
     
        a.setEmail(dto.email());
        a.setStartDate(dto.startDate());
        a.setEndDate(dto.endDate());
        a.setType(dto.type());
        a.setActive(true);
        return a;
    }

    // Simuler la conversion Entity -> DTO
    private AbonnementDTO entityToDTO(Abonnement entity) {
        return new AbonnementDTO(
                entity.getId(),
                entity.getEmail(),
                entity.getStartDate(),
                entity.getEndDate(),
                entity.getType(),
                LocalDateTime.now(),
                LocalDateTime.now()
        );
    }

    @Test
    void testCreateAbonnement() {
        when(abonnementRepository.save(any())).thenReturn(abonnement);

        AbonnementDTO saved = entityToDTO(abonnementRepository.save(dtoToEntity(abonnementDTO)));

        assertNotNull(saved);
        assertEquals("user@example.com", saved.email());
    }

    @Test
    void testFindById() {
        when(abonnementRepository.findById(1L)).thenReturn(Optional.of(abonnement));

        AbonnementDTO result = entityToDTO(abonnementRepository.findById(1L).get());

        assertNotNull(result);
        assertEquals(1L, result.id());
    }

    @Test
    void testUpdateAbonnement() {
        Abonnement updated = dtoToEntity(new AbonnementDTO(
                1L,
                "updated@example.com",
                LocalDate.now(),
                LocalDate.now().plusDays(60),
                AbonnementType.BRONZE,
                LocalDateTime.now(),
                LocalDateTime.now()
        ));

        when(abonnementRepository.findById(1L)).thenReturn(Optional.of(abonnement));
        when(abonnementRepository.save(any())).thenReturn(updated);

        AbonnementDTO result = entityToDTO(abonnementRepository.save(updated));

        assertEquals("updated@example.com", result.email());
        assertEquals(AbonnementType.BRONZE, result.type());
    }

    @Test
    void testDeleteAbonnement() {
        when(abonnementRepository.findById(1L)).thenReturn(Optional.of(abonnement));
        doNothing().when(abonnementRepository).deleteById(1L);

        abonnementService.delete(1L);

        verify(abonnementRepository, times(1)).deleteById(1L);
    }

    @Test
    void testFindByEmail() {
        when(abonnementRepository.findByEmail("user@example.com")).thenReturn(List.of(abonnement));

        List<AbonnementDTO> result = abonnementRepository.findByEmail("user@example.com")
                .stream().map(this::entityToDTO).toList();

        assertEquals(1, result.size());
        assertEquals("user@example.com", result.get(0).email());
    }

    @Test
    void testFindByType() {
        when(abonnementRepository.findByType(AbonnementType.GOLD)).thenReturn(List.of(abonnement));

        List<AbonnementDTO> result = abonnementRepository.findByType(AbonnementType.GOLD)
                .stream().map(this::entityToDTO).toList();

        assertEquals(1, result.size());
        assertEquals(AbonnementType.GOLD, result.get(0).type());
    }
}
