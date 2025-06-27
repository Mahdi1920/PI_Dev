package tn.esprit.pi.equipems;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.*;
import tn.esprit.pi.equipems.entity.InvitationEntity;
import tn.esprit.pi.equipems.entity.MembreEquipeEntity;
import tn.esprit.pi.equipems.mapper.MembreEquipeMapper;
import tn.esprit.pi.equipems.repository.InvitationRepository;
import tn.esprit.pi.equipems.repository.MembreEquipeRepository;
import tn.esprit.pi.equipems.services.InvitationService;
import tn.esprit.pi.equipems.services.MembreEquipeImpl;
import tn.starter.shared.common.dto.MembreEquipeDTO;
import tn.starter.shared.common.enums.Position;
import tn.starter.shared.common.enums.Status;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

public class MembreTest {

    @Mock
    private MembreEquipeRepository membreEquipeRepository;

    @Mock
    private MembreEquipeMapper membreEquipeMapper;

    @Mock
    private InvitationService invitationService;  // <-- ajouté ici

    @InjectMocks
    private MembreEquipeImpl membreEquipeService;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void testSendRequest() {
        String joueurId = "user1";
        String equipeId = "team1";
        Position position = Position.ATTAQUANT;

        InvitationEntity mockInvitation = new InvitationEntity();
        mockInvitation.setJoueurId(joueurId);
        mockInvitation.setEquipeId(equipeId);

        when(invitationService.createInvitation(joueurId, equipeId, position))
                .thenReturn(mockInvitation);

        InvitationEntity result = membreEquipeService.sendRequest(joueurId, equipeId, position);

        assertNotNull(result);
        assertEquals(joueurId, result.getJoueurId());
        assertEquals(equipeId, result.getEquipeId());
        assertSame(mockInvitation, result);  // optionnel: vérifie que c’est exactement le même objet

        verify(invitationService, times(1)).createInvitation(joueurId, equipeId, position);
    }



    @Test
    void testCancelRequest() {
        String invitationId = "inv123";

        InvitationEntity invitation = new InvitationEntity();
        invitation.setJoueurId(invitationId);

        // Mock la récupération via invitationService
        when(invitationService.getInvitationById(invitationId)).thenReturn(invitation);

        // Mock la suppression via invitationService
        doNothing().when(invitationService).deleteInvitation(invitationId);

        // Appel de la méthode à tester
        membreEquipeService.cancelRequest(invitationId);

        // Vérification que getInvitationById a bien été appelée
        verify(invitationService, times(1)).getInvitationById(invitationId);

        // Vérification que deleteInvitation a bien été appelée
        verify(invitationService, times(1)).deleteInvitation(invitationId);
    }
    @Test
    void testLeaveEquipe() {
        String joueurId = "123";

        // Créer un membre fictif associé au joueur (ici on utilise MembreEquipeEntity, cohérent avec les autres tests)
        MembreEquipeEntity membre = new MembreEquipeEntity();
        membre.setUserId(joueurId);
        membre.setEquipeId("equipe1");

        // Mock du repository pour retourner ce membre quand findByUserId est appelé
        when(membreEquipeRepository.findByUserId(joueurId))
                .thenReturn(List.of(membre));

        // Mock du service invitationService (void method)
        doNothing().when(invitationService).deleteAcceptedInvitation(joueurId, "equipe1");

        // Appeler la méthode à tester via l’objet injecté
        membreEquipeService.leaveEquipe(joueurId);

        // Vérifier que deleteAcceptedInvitation a bien été appelée
        verify(invitationService, times(1)).deleteAcceptedInvitation(joueurId, "equipe1");

        // Vérifier que deleteAll a été appelé avec la liste contenant le membre
        verify(membreEquipeRepository, times(1)).deleteAll(List.of(membre));
    }
    @Test
    void testGetMembresByUserId() {
        String userId = "user1";

        MembreEquipeEntity entity1 = new MembreEquipeEntity("user1", "Nom1", Position.ATTAQUANT, "team1", Status.ACCEPTED);
        MembreEquipeEntity entity2 = new MembreEquipeEntity("user1", "Nom2", Position.DEFENSEUR_DROIT, "team2", Status.ACCEPTED);

        when(membreEquipeRepository.findByUserId(userId))
                .thenReturn(Arrays.asList(entity1, entity2));

        MembreEquipeDTO dto1 = new MembreEquipeDTO(
                entity1.getUserId(),
                entity1.getNom(),
                null,
                entity1.getPosition(),
                entity1.getEquipeId(),
                entity1.getStatus()
        );

        MembreEquipeDTO dto2 = new MembreEquipeDTO(
                entity2.getUserId(),
                entity2.getNom(),
                null,
                entity2.getPosition(),
                entity2.getEquipeId(),
                entity2.getStatus()
        );

        when(membreEquipeMapper.toDto(entity1)).thenReturn(dto1);
        when(membreEquipeMapper.toDto(entity2)).thenReturn(dto2);

        List<MembreEquipeDTO> result = membreEquipeService.getMembresByUserId(userId);

        assertEquals(2, result.size());
        verify(membreEquipeRepository, times(1)).findByUserId(userId);
        verify(membreEquipeMapper, times(2)).toDto(any(MembreEquipeEntity.class));
    }
}
