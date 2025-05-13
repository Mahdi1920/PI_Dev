package tn.esprit.pi.equipems.repository;

import org.springframework.context.annotation.Primary;
import tn.esprit.pi.equipems.entity.EquipeEntity;
import tn.starter.shared.mongo.repositories.BaseRepository;

import java.util.List;

public interface EquipeRepository extends BaseRepository<EquipeEntity,String> {
    List<EquipeEntity> findByAdminId(String adminId);


}
