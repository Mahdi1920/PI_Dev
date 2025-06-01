package tn.esprit.pi.equipems.repository;

import tn.esprit.pi.equipems.entity.MembreEquipeEntity;
import tn.starter.shared.common.enums.Position;
import tn.starter.shared.common.enums.Status;
import tn.starter.shared.mongo.repositories.BaseRepository;

import java.util.List;
import java.util.Optional;

public interface MembreEquipeRepository extends BaseRepository<MembreEquipeEntity, String> {

    boolean existsByEquipeIdAndPosition(String equipeId, Position position);

    List<MembreEquipeEntity> findByUserId(String userId);

    List<MembreEquipeEntity> findByEquipeId(String equipeId);
    List<MembreEquipeEntity> findByEquipeIdAndStatus(String equipeId, Status status);


}
