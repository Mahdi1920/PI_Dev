package tn.esprit.reclamationms.services;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import tn.esprit.reclamationms.entities.Reclamation;
import tn.esprit.reclamationms.mappers.ReclamationMapper;
import tn.esprit.reclamationms.repositories.ReclamationRepository;
import tn.starter.shared.common.dto.ReclamationDTO;
import tn.starter.shared.common.utils.EmailService;
import tn.starter.shared.common.utils.KeycloakUtils;
import tn.starter.shared.mongo.services.IGenericServiceImpl;

@Slf4j
@Service
@RequiredArgsConstructor
public class ReclamationImpl extends IGenericServiceImpl<ReclamationDTO, Reclamation, String>
        implements IReclamationInterface {

    private final EmailService emailService;
    private final KeycloakUtils keycloakUtils;

    @Override
    public ReclamationDTO addWithEmail(ReclamationDTO dto) {
        // 🛠 Créer un nouveau DTO avec le username "omar"
        ReclamationDTO updatedDto = new ReclamationDTO(
                dto.id(),
                dto.userid(),
                keycloakUtils.getCurrentUserFirstName(), // Set username here
                dto.content()
        );

        // 🧠 Enregistrer la réclamation
        ReclamationDTO saved = super.add(updatedDto);


        // 📧 Récupérer l'email de l'utilisateur connecté
        String email = keycloakUtils.getCurrentUserEmail();

        // 📩 Préparer le contenu du mail
        String subject = "Réclamation enregistrée";
        String message = "Nous avons bien reçu votre réclamation.";


        try {
            emailService.sendEmail(
                    email,
                    subject,
                    message,
                    null,
                    null,
                    null,
                    null
            );
        } catch (Exception e) {
            throw new RuntimeException("Réclamation enregistrée, mais échec de l'envoi d'email", e);
        }

        return saved;
    }
}
