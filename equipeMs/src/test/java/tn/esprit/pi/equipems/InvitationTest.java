package tn.esprit.pi.equipems;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.*;
import org.springframework.test.util.ReflectionTestUtils;
import tn.esprit.pi.equipems.entity.InvitationEntity;
import tn.esprit.pi.equipems.repository.InvitationRepository;
import tn.esprit.pi.equipems.services.InvitationServiceImpl;
import tn.starter.shared.common.enums.Position;
import tn.starter.shared.common.enums.Status;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;
public class InvitationTest {

    @Mock
    private InvitationRepository invitationRepository;

    @InjectMocks
    private InvitationServiceImpl invitationService;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void testCreateInvitation_Success() {
        String joueurId = "user123";
        String equipeId = "team456";
        Position position = Position.DEFENSEUR_GAUCHE;

        InvitationEntity invitationToSave = new InvitationEntity();
        invitationToSave.setJoueurId(joueurId);
        invitationToSave.setEquipeId(equipeId);
        invitationToSave.setPosition(position);
        invitationToSave.setStatus(Status.PENDING);

        InvitationEntity savedInvitation = new InvitationEntity();
        ReflectionTestUtils.setField(savedInvitation, "id", "inv789");
        savedInvitation.setJoueurId(joueurId);
        savedInvitation.setEquipeId(equipeId);
        savedInvitation.setPosition(position);
        savedInvitation.setStatus(Status.PENDING);

        // Mock le comportement du repository.save pour retourner savedInvitation
        when(invitationRepository.save(any(InvitationEntity.class))).thenReturn(savedInvitation);

        InvitationEntity result = invitationService.createInvitation(joueurId, equipeId, position);

        assertNotNull(result);
        assertEquals("inv789", result.getId());
        assertEquals(joueurId, result.getJoueurId());
        assertEquals(equipeId, result.getEquipeId());
        assertEquals(position, result.getPosition());
        assertEquals(Status.PENDING, result.getStatus());

        // Vérifie que repository.save a bien été appelé une fois
        verify(invitationRepository, times(1)).save(any(InvitationEntity.class));
    }

    @Test
    void testCreateInvitation_ThrowsException_WhenNullParams() {
        assertThrows(IllegalArgumentException.class, () -> {
            invitationService.createInvitation(null, "team", Position.ATTAQUANT);
        });

        assertThrows(IllegalArgumentException.class, () -> {
            invitationService.createInvitation("user", null, Position.ATTAQUANT);
        });

        assertThrows(IllegalArgumentException.class, () -> {
            invitationService.createInvitation("user", "team", null);
        });
    }
}
