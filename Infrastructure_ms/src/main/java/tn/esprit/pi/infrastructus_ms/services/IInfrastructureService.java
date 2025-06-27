package tn.esprit.pi.infrastructus_ms.services;

import tn.starter.shared.common.dto.InfrastructureDTO;
import tn.starter.shared.jpa.services.IGenericService;

import java.util.List;

public interface IInfrastructureService extends IGenericService <InfrastructureDTO, Long> {
    public List<InfrastructureDTO> findByAvailability(Boolean disponible);
    public List<InfrastructureDTO> findByType(String type);
    public List<InfrastructureDTO> searchByName(String keyword);
    public List<InfrastructureDTO> searchByLocation(String location);

}
