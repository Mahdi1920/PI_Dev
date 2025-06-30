package tn.esprit.pi.infrastructus_ms;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.*;
import tn.esprit.pi.infrastructus_ms.entities.Abonnement;
import tn.starter.shared.common.dto.AbonnementDTO;
import tn.starter.shared.common.enums.AbonnementType;
import tn.esprit.pi.infrastructus_ms.repositories.AbonnementRepository;
import tn.esprit.pi.infrastructus_ms.services.IAbonnementServiceImpl;
import tn.esprit.pi.infrastructus_ms.mappers.AbonnementMapper; // <-- Add this import

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.*;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

public class AbonnementServiceImplTest {

    @Mock
    private AbonnementRepository abonnementRepository;

    @Mock
    private AbonnementMapper abonnementMapper; // <-- Mock the mapper

    @InjectMocks
    private IAbonnementServiceImpl abonnementService;

    private Abonnement abonnement;
    private AbonnementDTO abonnementDTO;

    @BeforeEach
    void setUp() throws Exception {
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

        // Mock the mapper behavior
        when(abonnementMapper.toEntity(any(AbonnementDTO.class))).thenReturn(abonnement);
        when(abonnementMapper.toDto(any(Abonnement.class))).thenReturn(abonnementDTO);

        // Inject the mapper mock into the superclass field
        java.lang.reflect.Field mapperField = IAbonnementServiceImpl.class.getSuperclass().getDeclaredField("mapper");
        mapperField.setAccessible(true);
        mapperField.set(abonnementService, abonnementMapper);

        // Inject the repository mock into the superclass field
        java.lang.reflect.Field repositoryField = IAbonnementServiceImpl.class.getSuperclass().getDeclaredField("repository");
        repositoryField.setAccessible(true);
        repositoryField.set(abonnementService, abonnementRepository);
    }

    @Test
    void testCreateAbonnement() {
        when(abonnementRepository.save(any())).thenReturn(abonnement);

        AbonnementDTO saved = abonnementService.add(abonnementDTO);

        assertNotNull(saved);
        assertEquals("user@example.com", saved.email());
        verify(abonnementRepository, times(1)).save(any());
        verify(abonnementMapper, times(1)).toEntity(any(AbonnementDTO.class));
        verify(abonnementMapper, times(1)).toDto(any(Abonnement.class));
    }

    @Test
    void testFindById() {
        when(abonnementRepository.findById(1L)).thenReturn(Optional.of(abonnement));

        AbonnementDTO result = abonnementService.retrieveById(1L);

        assertNotNull(result);
        assertEquals(1L, result.id());
        verify(abonnementRepository, times(1)).findById(1L);
        verify(abonnementMapper, times(1)).toDto(any(Abonnement.class));
    }

    @Test
    void testUpdateAbonnement() {
        Abonnement updated = new Abonnement();
        updated.setEmail("updated@example.com");
        updated.setStartDate(LocalDate.now());
        updated.setEndDate(LocalDate.now().plusDays(60));
        updated.setType(AbonnementType.BRONZE);
        updated.setActive(true);

        AbonnementDTO updatedDTO = new AbonnementDTO(
                1L,
                "updated@example.com",
                LocalDate.now(),
                LocalDate.now().plusDays(60),
                AbonnementType.BRONZE,
                LocalDateTime.now(),
                LocalDateTime.now()
        );

        when(abonnementRepository.findById(1L)).thenReturn(Optional.of(abonnement));
        when(abonnementRepository.save(any())).thenReturn(updated);
        doAnswer(invocation -> {
            AbonnementDTO dto = invocation.getArgument(0);
            Abonnement entity = invocation.getArgument(1);
            entity.setEmail(dto.email());
            entity.setStartDate(dto.startDate());
            entity.setEndDate(dto.endDate());
            entity.setType(dto.type());
            entity.setActive(true);
            return null;
        }).when(abonnementMapper).updateEntityFromDto(any(AbonnementDTO.class), any(Abonnement.class));
        when(abonnementMapper.toDto(any(Abonnement.class))).thenReturn(updatedDTO);

        AbonnementDTO result = abonnementService.update(updatedDTO);

        assertEquals("updated@example.com", result.email());
        assertEquals(AbonnementType.BRONZE, result.type());
        verify(abonnementRepository, times(1)).findById(1L);
        verify(abonnementRepository, times(1)).save(any());
        verify(abonnementMapper, atLeastOnce()).updateEntityFromDto(any(AbonnementDTO.class), any(Abonnement.class));
        verify(abonnementMapper, atLeastOnce()).toDto(any(Abonnement.class));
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
        when(abonnementMapper.toListDto(List.of(abonnement))).thenReturn(List.of(abonnementDTO));

        List<AbonnementDTO> result = abonnementService.findByEmail("user@example.com");

        assertEquals(1, result.size());
        assertEquals("user@example.com", result.get(0).email());
        verify(abonnementRepository, times(1)).findByEmail("user@example.com");
        verify(abonnementMapper, times(1)).toListDto(List.of(abonnement));
    }

    @Test
    void testFindByType() {
        when(abonnementRepository.findByType(AbonnementType.GOLD)).thenReturn(List.of(abonnement));
        when(abonnementMapper.toListDto(List.of(abonnement))).thenReturn(List.of(abonnementDTO));

        List<AbonnementDTO> result = abonnementService.findByType(AbonnementType.GOLD);

        assertEquals(1, result.size());
        assertEquals(AbonnementType.GOLD, result.get(0).type());
        verify(abonnementRepository, times(1)).findByType(AbonnementType.GOLD);
        verify(abonnementMapper, times(1)).toListDto(List.of(abonnement));
    }
}
