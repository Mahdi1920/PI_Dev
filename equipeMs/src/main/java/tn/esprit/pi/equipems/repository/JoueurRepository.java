package tn.esprit.pi.equipems.repository;

import org.springframework.context.annotation.Primary;
import tn.esprit.pi.equipems.entity.EquipeEntity;
import tn.esprit.pi.equipems.entity.JoueurEntity;
import tn.starter.shared.mongo.repositories.BaseRepository;


public interface JoueurRepository extends BaseRepository<JoueurEntity,String> {
}
