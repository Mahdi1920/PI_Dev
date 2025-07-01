package tn.esprit.pi.equipems.repository;

import tn.esprit.pi.equipems.entity.EquipeEntity;
import tn.starter.shared.common.enums.StatutEquipe;
import tn.starter.shared.common.enums.TypeEquipe;
import tn.starter.shared.mongo.repositories.BaseRepository;

import java.util.List;

public interface EquipeRepository extends BaseRepository<EquipeEntity,String> {

    List<EquipeEntity> findByAdminId(String adminId);
    List<EquipeEntity> findByTypeEquipeAndStatutEquipe(TypeEquipe typeEquipe, StatutEquipe statutEquipe);


}
