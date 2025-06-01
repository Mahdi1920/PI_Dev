package tn.esprit.pi.equipems.repository;

import org.springframework.context.annotation.Primary;
import tn.esprit.pi.equipems.entity.EquipeEntity;
import tn.esprit.pi.equipems.entity.MembreEquipeEntity;
import tn.starter.shared.common.enums.Status;
import tn.starter.shared.common.enums.StatutEquipe;
import tn.starter.shared.common.enums.TypeEquipe;
import tn.starter.shared.mongo.repositories.BaseRepository;

import java.util.List;
import java.util.Optional;

public interface EquipeRepository extends BaseRepository<EquipeEntity,String> {

    List<EquipeEntity> findByAdminId(String adminId);
    List<EquipeEntity> findByTypeEquipeAndStatutEquipe(TypeEquipe typeEquipe, StatutEquipe statutEquipe);


}
