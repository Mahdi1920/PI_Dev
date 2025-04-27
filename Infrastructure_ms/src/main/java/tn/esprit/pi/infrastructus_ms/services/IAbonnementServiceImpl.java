package tn.esprit.pi.infrastructus_ms.services;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import tn.esprit.pi.infrastructus_ms.entities.Abonnement;
import tn.starter.shared.common.dto.AbonnementDTO;
import tn.starter.shared.jpa.services.IGenericServiceImpl;

@Service
@RequiredArgsConstructor
public class IAbonnementServiceImpl extends IGenericServiceImpl<AbonnementDTO,Abonnement,Long> implements IAbonnementService {
}
