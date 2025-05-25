package tn.esprit.pi.infrastructus_ms.services;

import tn.esprit.pi.infrastructus_ms.entities.Abonnement;
import tn.esprit.pi.infrastructus_ms.mappers.AbonnementMapper;
import tn.esprit.pi.infrastructus_ms.repositories.AbonnementRepository;
import tn.starter.shared.common.dto.AbonnementDTO;
import tn.starter.shared.common.enumes.AbonnementType;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.time.LocalDate;
import java.util.List;

import tn.starter.shared.jpa.services.IGenericServiceImpl;

@Service
@RequiredArgsConstructor
public class IAbonnementServiceImpl extends IGenericServiceImpl<AbonnementDTO,Abonnement,Long> implements IAbonnementService {

    private final AbonnementRepository repository;
    private final AbonnementMapper mapper;

    @Override
    public List<AbonnementDTO> findByUserId(String userId) {
        return mapper.toListDto(repository.findByUserId(userId));
    }
    
    @Override
    public List<AbonnementDTO> findByType(AbonnementType type) {
        return mapper.toListDto(repository.findByType(type));
    }
    
    @Override
    public List<AbonnementDTO> findActiveAbonnements(String userId) {
        return mapper.toListDto(
                repository.findByUserIdAndEndDateAfter(userId, LocalDate.now())
        );
    }


}