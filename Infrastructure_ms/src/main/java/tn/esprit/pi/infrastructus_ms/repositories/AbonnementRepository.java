package tn.esprit.pi.infrastructus_ms.repositories;

import org.springframework.stereotype.Repository;
import tn.esprit.pi.infrastructus_ms.entities.Abonnement;
import tn.starter.shared.common.enumes.AbonnementType;
import tn.starter.shared.jpa.repositories.BaseRepository;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface AbonnementRepository extends BaseRepository<Abonnement, Long> {
    
    List<Abonnement> findByUserId(String userId);
    
    List<Abonnement> findByType(AbonnementType type);
    
    List<Abonnement> findByEndDateAfter(LocalDate date);

    List<Abonnement> findByUserIdAndEndDateAfter(String userId, LocalDate date);
}