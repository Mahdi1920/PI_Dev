package tn.esprit.pi.equipems;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.*;
import tn.esprit.pi.equipems.services.EquipeService;
import tn.starter.shared.common.dto.EquipeDTO;
import tn.starter.shared.common.enums.StatutEquipe;
import tn.starter.shared.common.enums.TypeEquipe;
import java.util.Optional;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class EquipeTest {

    @Mock
    private EquipeService equipeService;

    private EquipeDTO equipeDTO;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
        equipeDTO = new EquipeDTO(
                "1",
                "Team A",
                "Description",
                "admin1",
                null,
                StatutEquipe.EN_ATTENTE,
                TypeEquipe.FOOTBALL
        );
    }

    @Test
    void testCreateEquipe() {
        when(equipeService.add(equipeDTO)).thenReturn(equipeDTO);
        EquipeDTO created = equipeService.add(equipeDTO);
        assertNotNull(created);
        assertEquals("Team A", created.nom());
        verify(equipeService, times(1)).add(equipeDTO);
    }

    @Test
    void testReadEquipe() {
        when(equipeService.retrieveById("1")).thenReturn(Optional.of(equipeDTO).orElse(null));
        EquipeDTO found = equipeService.retrieveById("1");
        System.err.println("Found Equipe: " + found);
        assertNotNull(found);
        assertEquals("1", found.id());
        verify(equipeService, times(1)).retrieveById("1");
    }

    @Test
    void testUpdateEquipe() {
        when(equipeService.retrieveById("1")).thenReturn(Optional.of(equipeDTO).orElse(null));
        when(equipeService.update(equipeDTO)).thenReturn(equipeDTO);
        EquipeDTO updated = equipeService.update(equipeDTO);
        assertNotNull(updated);
        assertEquals("Team A", updated.nom());
        verify(equipeService, times(1)).update(equipeDTO);
    }

    @Test
    void testDeleteEquipe() {
        doNothing().when(equipeService).delete("1");
        equipeService.delete("1");
        verify(equipeService, times(1)).delete("1");
    }
}
