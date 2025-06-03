package tn.esprit.pi.infrastructus_ms.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import tn.esprit.pi.infrastructus_ms.entities.Infrastructure;
import tn.starter.shared.jpa.repositories.BaseRepository;

import java.util.List;

@Repository
public interface InfrastructureRepository extends BaseRepository<Infrastructure, Long> {
    
    List<Infrastructure> findByDisponible(Boolean disponible);
    
    List<Infrastructure> findByType(String type);
    
    List<Infrastructure> findByNomContaining(String keyword);
    
    List<Infrastructure> findByLocalisationContaining(String location);

}