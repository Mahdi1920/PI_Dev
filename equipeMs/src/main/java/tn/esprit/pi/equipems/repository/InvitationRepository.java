package tn.esprit.pi.equipems.repository;

import tn.esprit.pi.equipems.entity.InvitationEntity;
import tn.starter.shared.common.enums.Status;
import tn.starter.shared.mongo.repositories.BaseRepository;
import java.util.List;

public interface InvitationRepository extends BaseRepository<InvitationEntity, String> {


    // Trouver les invitations par ID du joueur
    List<InvitationEntity> findByJoueurId(String joueurId);

    // Trouver les invitations par ID de l'équipe
    List<InvitationEntity> findByEquipeId(String equipeId);

}
