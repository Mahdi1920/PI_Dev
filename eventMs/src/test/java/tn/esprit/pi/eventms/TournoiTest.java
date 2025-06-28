package tn.esprit.pi.eventms;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.*;
import tn.esprit.pi.eventms.entity.TournoiEntity;
import tn.esprit.pi.eventms.repository.MatchRepository;
import tn.esprit.pi.eventms.repository.TournoiRepository;
import tn.esprit.pi.eventms.services.TournoiServiceImp;
import tn.starter.shared.common.dto.EquipeDTO;
import tn.starter.shared.common.dto.TournoiDTO;
import tn.starter.shared.common.enums.StatutEquipe;
import tn.starter.shared.common.enums.TypeEquipe;
import tn.starter.shared.common.enums.TypeTournoi;

import java.time.LocalDateTime;
import java.util.*;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class TournoiServiceImpTest {

    @Mock
    private TournoiRepository tournoiRepository;

    @Mock
    private MatchRepository matchRepository;

    @Mock
    private tn.esprit.pi.eventms.FeignClient.EquipeClient equipeClient;

    @InjectMocks
    private TournoiServiceImp tournoiService;

    private TournoiDTO tournoiDTO;
    private TournoiEntity tournoiEntity;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);

        tournoiDTO = new TournoiDTO(
                null,
                TypeTournoi.ELIMINATION_DIRECTE,
                "Test Tournoi",
                LocalDateTime.now().plusDays(1),
                null,
                4L,
                LocalDateTime.now().plusDays(8),
                Collections.emptyList(),
                TypeEquipe.FOOTBALL
        );

        tournoiEntity = new TournoiEntity();
        tournoiEntity.setId(1L);
        tournoiEntity.setNom(tournoiDTO.nom());
        tournoiEntity.setTypeTournoi(tournoiDTO.typeTournoi());
        tournoiEntity.setStartDate(tournoiDTO.startDate());
        tournoiEntity.setStatut(null);
        tournoiEntity.setNombreEquipes(tournoiDTO.nombreEquipes());
        tournoiEntity.setEndDate(tournoiDTO.endDate());
        tournoiEntity.setTypeEquipe(tournoiDTO.typeEquipe());
    }

    @Test
    void testAddTournoi_Success() {
        when(tournoiRepository.save(any(TournoiEntity.class))).thenAnswer(invocation -> {
            TournoiEntity arg = invocation.getArgument(0);
            arg.setId(1L); // simuler l’assignation d’ID
            return arg;
        });

        TournoiDTO result = tournoiService.add(tournoiDTO);

        assertNotNull(result);
        assertEquals("Test Tournoi", result.nom());
        assertEquals(TypeTournoi.ELIMINATION_DIRECTE, result.typeTournoi());
        assertEquals(4L, result.nombreEquipes());
        verify(tournoiRepository, times(1)).save(any());
    }

    @Test
    void testAddTournoi_WithStartDateInPast_ShouldThrow() {
        TournoiDTO dtoAvecDatePasse = new TournoiDTO(
                null,
                TypeTournoi.ELIMINATION_DIRECTE,
                "Tournoi Passe",
                LocalDateTime.now().minusDays(1),
                null,
                4L,
                null,
                Collections.emptyList(),
                TypeEquipe.BASKETBALL
        );

        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () -> {
            tournoiService.add(dtoAvecDatePasse);
        });

        assertEquals("La date de début du tournoi doit être aujourd'hui ou dans le futur.", exception.getMessage());
        verify(tournoiRepository, never()).save(any());
    }

    @Test
    void testGenerateMatchesForTournoi_Success() {
        // Création et initialisation d'un tournoiEntity (attention à l'ID)
        TournoiEntity tournoiEntity = new TournoiEntity();
        tournoiEntity.setId(1L);
        tournoiEntity.setTypeTournoi(TypeTournoi.ELIMINATION_DIRECTE);
        tournoiEntity.setNombreEquipes(4L);
        tournoiEntity.setTypeEquipe(TypeEquipe.FOOTBALL); // TypeEquipe attendu

        // Préparer les équipes simulées dans une liste mutable
        List<EquipeDTO> equipes = new ArrayList<>(List.of(
                new EquipeDTO("e1", "Equipe 1", "Description équipe 1", "admin1", "image1.png", StatutEquipe.EN_ATTENTE, TypeEquipe.FOOTBALL),
                new EquipeDTO("e2", "Equipe 2", "Description équipe 2", "admin2", "image2.png", StatutEquipe.ACTIVE, TypeEquipe.FOOTBALL),
                new EquipeDTO("e3", "Equipe 3", "Description équipe 3", "admin3", "image3.png", StatutEquipe.ACTIVE, TypeEquipe.FOOTBALL),
                new EquipeDTO("e4", "Equipe 4", "Description équipe 4", "admin4", "image4.png", StatutEquipe.ACTIVE, TypeEquipe.FOOTBALL)
        ));

        // Mock des dépendances
        when(tournoiRepository.findById(1L)).thenReturn(Optional.of(tournoiEntity));
        when(equipeClient.getEquipesCompletesByType(TypeEquipe.FOOTBALL.name())).thenReturn(equipes);
        when(matchRepository.saveAll(anyList())).thenAnswer(invocation -> invocation.getArgument(0));

        // Exécution et vérifications
        assertDoesNotThrow(() -> {
            tournoiService.generateMatchesForTournoi(1L);
        });

        verify(matchRepository, times(1)).saveAll(anyList());
    }

    // Ajouter d’autres tests pour startTournoi, avancerTournoi, createAmicalMatch, etc.

}
