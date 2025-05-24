package tn.esprit.pi.equipems.repository;

import tn.esprit.pi.equipems.entity.InvitationEntity;
import tn.starter.shared.common.enums.Status;
import tn.starter.shared.mongo.repositories.BaseRepository;

import java.util.List;

public interface InvitationRepository extends BaseRepository<InvitationEntity, String> {

    List<InvitationEntity> findByJoueurId(String joueurId);

    List<InvitationEntity> findByEquipeId(String equipeId);

    List<InvitationEntity> findByEquipeIdAndStatus(String equipeId, Status status);
    InvitationEntity findByJoueurIdAndEquipeIdAndStatus(String joueurId, String equipeId, Status status);

    List<InvitationEntity> findByEquipeIdIn(List<String> equipeIds);
    List<InvitationEntity> findByEquipeIdAndPositionAndIdNot(
            String equipeId,
            String position,
            String id
    );

}
