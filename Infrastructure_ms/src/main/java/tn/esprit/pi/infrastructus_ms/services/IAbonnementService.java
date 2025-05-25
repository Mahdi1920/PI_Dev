package tn.esprit.pi.infrastructus_ms.services;

import tn.starter.shared.common.dto.AbonnementDTO;
import tn.starter.shared.common.enumes.AbonnementType;
import tn.starter.shared.jpa.services.IGenericService;

import java.util.List;

public interface IAbonnementService extends IGenericService<AbonnementDTO, Long> {
    List<AbonnementDTO> findByUserId(String userId);
    List<AbonnementDTO> findByType(AbonnementType type);
    List<AbonnementDTO> findActiveAbonnements(String userId);
}