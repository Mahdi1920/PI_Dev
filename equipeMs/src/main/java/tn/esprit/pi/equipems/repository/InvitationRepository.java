package tn.esprit.pi.equipems.repository;

import tn.esprit.pi.equipems.entity.InvitationEntity;
import tn.starter.shared.mongo.repositories.BaseRepository;
import java.util.List;

public interface InvitationRepository extends BaseRepository<InvitationEntity,String> {

    List<InvitationEntity> findByReceiverId(String receiverId);

    List<InvitationEntity> findByTeamId(String teamId);
}
