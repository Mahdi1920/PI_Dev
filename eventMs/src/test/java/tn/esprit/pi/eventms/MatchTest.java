package tn.esprit.pi.eventms;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.*;
import org.springframework.test.util.ReflectionTestUtils;
import tn.esprit.pi.eventms.entity.MatchEntity;
import tn.esprit.pi.eventms.repository.MatchRepository;
import tn.esprit.pi.eventms.services.MatchServiceImp;
import tn.starter.shared.common.dto.MatchDTO;
import tn.starter.shared.common.mappers.GenericMapper;

import java.time.LocalDateTime;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;
public class MatchTest {


    @Mock
    private MatchRepository matchRepository;

    @Mock
    private GenericMapper<MatchDTO, MatchEntity> mapper;

    @InjectMocks
    private MatchServiceImp matchService;

    private MatchEntity matchEntity;
    private MatchDTO matchDTO;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);

        // 🛠️ Injection manuelle dans les champs hérités de IGenericServiceImpl
        ReflectionTestUtils.setField(matchService, "repository", matchRepository);
        ReflectionTestUtils.setField(matchService, "mapper", mapper);

        // Exemple de données
        matchEntity = MatchEntity.builder()
                .label("Test Match")
                .equipeAId("1")
                .equipeBId("2")
                .dateMatch(LocalDateTime.now().plusDays(1))
                .build();

        matchDTO = new MatchDTO(
                1L,
                "Test Match",
                "1",
                "2",
                LocalDateTime.now().plusDays(1),
                null,
                null
        );
    }

    @Test
    void testAddMatch() {
        when(mapper.toEntity(matchDTO)).thenReturn(matchEntity);
        when(matchRepository.save(matchEntity)).thenReturn(matchEntity);
        when(mapper.toDto(matchEntity)).thenReturn(matchDTO);

        MatchDTO result = matchService.add(matchDTO);

        assertNotNull(result);
        assertEquals("Test Match", result.label());
        verify(matchRepository, times(1)).save(matchEntity);
    }

    @Test
    void testUpdateMatch() {
        when(matchRepository.findById(1L)).thenReturn(Optional.of(matchEntity));
        when(mapper.toEntity(matchDTO)).thenReturn(matchEntity);
        when(matchRepository.save(matchEntity)).thenReturn(matchEntity);
        when(mapper.toDto(matchEntity)).thenReturn(matchDTO);

        MatchDTO result = matchService.update(matchDTO);

        assertNotNull(result);
        assertEquals("Test Match", result.label());
        verify(matchRepository, times(1)).save(matchEntity);
    }

    @Test
    void testRetrieveById() {
        when(matchRepository.findById(1L)).thenReturn(Optional.of(matchEntity));
        when(mapper.toDto(matchEntity)).thenReturn(matchDTO);

        MatchDTO result = matchService.retrieveById(1L);

        assertNotNull(result);
        assertEquals(1L, result.id());
    }

    @Test
    void testDelete() {
        doNothing().when(matchRepository).deleteById(1L);
        matchService.delete(1L);
        verify(matchRepository, times(1)).deleteById(1L);
    }
}
