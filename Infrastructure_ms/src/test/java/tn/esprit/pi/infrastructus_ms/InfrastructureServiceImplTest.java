package tn.esprit.pi.infrastructus_ms;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import tn.starter.shared.common.dto.InfrastructureDTO;
import tn.esprit.pi.infrastructus_ms.entities.Infrastructure;
import tn.esprit.pi.infrastructus_ms.mappers.InfrastructureMapper;
import tn.esprit.pi.infrastructus_ms.repositories.InfrastructureRepository;
import tn.esprit.pi.infrastructus_ms.services.IInfrastructureServiceImpl;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

public class InfrastructureServiceImplTest {

    @Mock
    private InfrastructureRepository infrastructureRepository;

    @Mock
    private InfrastructureMapper mapper;

    @InjectMocks
    private IInfrastructureServiceImpl infrastructureService;
    private Infrastructure infrastructure;
    private InfrastructureDTO infrastructureDTO;
    private InfrastructureDTO infra1, infra2;

    @BeforeEach
    void setUp() throws Exception {
        MockitoAnnotations.openMocks(this);

        infrastructure = Infrastructure.builder()
                .nom("Stade Olympique")
                .type("Stade")
                .localisation("Tunis")
                .disponible(true)
                .build();

        infrastructureDTO = new InfrastructureDTO(
                1L, "Stade Olympique", "Stade", "Tunis", true,
                LocalDateTime.now(), LocalDateTime.now()
        );

        infra1 = new InfrastructureDTO(
                1L, "Stade Olympique", "Stade", "Tunis", true,
                LocalDateTime.now(), LocalDateTime.now()
        );

        infra2 = new InfrastructureDTO(
                2L, "Piscine Municipale", "Piscine", "Sfax", false,
                LocalDateTime.now(), LocalDateTime.now()
        );

        // Mock mapping behavior
        when(mapper.toDto(any(Infrastructure.class))).thenReturn(infra1); // or infra2 as needed
        when(mapper.toEntity(any(InfrastructureDTO.class))).thenReturn(infrastructure);

        // Inject the mapper and repository mocks into the superclass fields
        java.lang.reflect.Field mapperField = IInfrastructureServiceImpl.class.getSuperclass().getDeclaredField("mapper");
        mapperField.setAccessible(true);
        mapperField.set(infrastructureService, mapper);

        java.lang.reflect.Field repositoryField = IInfrastructureServiceImpl.class.getSuperclass().getDeclaredField("repository");
        repositoryField.setAccessible(true);
        repositoryField.set(infrastructureService, infrastructureRepository);
    }

    // CREATE
    @Test
    void testCreateInfrastructure() {
        when(infrastructureRepository.save(any())).thenReturn(infrastructure);
        when(mapper.toDto(infrastructure)).thenReturn(infrastructureDTO);
        when(mapper.toEntity(infrastructureDTO)).thenReturn(infrastructure);

        InfrastructureDTO saved = infrastructureService.add(infrastructureDTO);
        assertNotNull(saved);
        assertEquals("Stade Olympique", saved.nom());
    }

    // READ
    @Test
    void testGetInfrastructureById() {
        when(infrastructureRepository.findById(1L)).thenReturn(Optional.of(infrastructure));
        when(mapper.toDto(infrastructure)).thenReturn(infrastructureDTO);

        InfrastructureDTO found = infrastructureService.retrieveById(1L);

        assertNotNull(found);
        assertEquals(1L, found.id());
    }

    // UPDATE
    @Test
    void testUpdateInfrastructure() {
        Infrastructure updatedInfra = Infrastructure.builder()
                .nom("Stade Renové")
                .type("Stade")
                .localisation("Tunis")
                .disponible(true)
                .build();

        InfrastructureDTO updatedDTO = new InfrastructureDTO(
                1L,
                "Stade Renové",
                "Stade",
                "Tunis",
                true,
                LocalDateTime.now(),
                LocalDateTime.now()
        );

        when(infrastructureRepository.findById(1L)).thenReturn(Optional.of(infrastructure));
        when(infrastructureRepository.save(any())).thenReturn(updatedInfra);
        when(mapper.toDto(updatedInfra)).thenReturn(updatedDTO);
        when(mapper.toEntity(updatedDTO)).thenReturn(updatedInfra);

        InfrastructureDTO result = infrastructureService.update(updatedDTO);

        assertNotNull(result);
        assertEquals("Stade Renové", result.nom());
    }

    // DELETE
    @Test
    void testDeleteInfrastructure() {
        when(infrastructureRepository.findById(1L)).thenReturn(Optional.of(infrastructure));
        doNothing().when(infrastructureRepository).deleteById(1L);

        assertDoesNotThrow(() -> infrastructureService.delete(1L));
        verify(infrastructureRepository, times(1)).deleteById(1L);
    }

    // LIST
    @Test
    void testFindAll() {
        when(infrastructureRepository.findAll()).thenReturn(List.of(infrastructure));
        when(mapper.toListDto(List.of(infrastructure))).thenReturn(List.of(infrastructureDTO));

        List<InfrastructureDTO> result = infrastructureService.retrieveAll();
        assertEquals(1, result.size());
        assertEquals("Stade Olympique", result.get(0).nom());
    }

    @Test
    void testFindByAvailability() {
        when(infrastructureRepository.findByDisponible(true)).thenReturn(List.of(infrastructure));
        when(mapper.toListDto(List.of(infrastructure))).thenReturn(List.of(infra1));

        List<InfrastructureDTO> result = infrastructureService.findByAvailability(true);

        assertEquals(1, result.size());
        assertTrue(result.get(0).disponible());
    }

    @Test
    void testFindByType() {
        infrastructure.setType("Piscine");
        when(infrastructureRepository.findByType("Piscine")).thenReturn(List.of(infrastructure));
        when(mapper.toListDto(List.of(infrastructure))).thenReturn(List.of(infra2));

        List<InfrastructureDTO> result = infrastructureService.findByType("Piscine");

        assertEquals(1, result.size());
        assertEquals("Piscine", result.get(0).type());
    }

    @Test
    void testSearchByName() {
        when(infrastructureRepository.findByNomContaining("Stade")).thenReturn(List.of(infrastructure));
        when(mapper.toListDto(List.of(infrastructure))).thenReturn(List.of(infra1));

        List<InfrastructureDTO> result = infrastructureService.searchByName("Stade");

        assertFalse(result.isEmpty());
        assertTrue(result.get(0).nom().contains("Stade"));
    }

    @Test
    void testSearchByLocation() {
        infrastructure.setLocalisation("Sfax");
        when(infrastructureRepository.findByLocalisationContaining("Sfax")).thenReturn(List.of(infrastructure));
        when(mapper.toListDto(List.of(infrastructure))).thenReturn(List.of(infra2));

        List<InfrastructureDTO> result = infrastructureService.searchByLocation("Sfax");

        assertEquals("Sfax", result.get(0).localisation());
    }
}
