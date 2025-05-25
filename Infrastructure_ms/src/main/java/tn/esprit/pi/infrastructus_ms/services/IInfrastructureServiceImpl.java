package tn.esprit.pi.infrastructus_ms.services;
import tn.esprit.pi.infrastructus_ms.entities.Infrastructure;
import tn.esprit.pi.infrastructus_ms.exception.ResourceNotFoundException;
import tn.esprit.pi.infrastructus_ms.mappers.InfrastructureMapper;
import tn.esprit.pi.infrastructus_ms.repositories.InfrastructureRepository;
import tn.starter.shared.common.dto.InfrastructureDTO;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import tn.starter.shared.jpa.services.IGenericServiceImpl;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class IInfrastructureServiceImpl extends IGenericServiceImpl<InfrastructureDTO, Infrastructure,Long> implements IInfrastructureService {
    
    private final InfrastructureRepository repository;
    private final InfrastructureMapper infrastructureMapper;




    
    @Override
    public List<InfrastructureDTO> findByAvailability(Boolean disponible) {
        return infrastructureMapper.toListDto(repository.findByDisponible(disponible));
    }
    
    @Override
    public List<InfrastructureDTO> findByType(String type) {
        return infrastructureMapper.toListDto(repository.findByType(type));
    }
    
    @Override
    public List<InfrastructureDTO> searchByName(String keyword) {
        return infrastructureMapper.toListDto(repository.findByNomContaining(keyword));
    }
    
    @Override
    public List<InfrastructureDTO> searchByLocation(String location) {
        return infrastructureMapper.toListDto(repository.findByLocalisationContaining(location));
    }



}