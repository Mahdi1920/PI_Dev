package tn.esprit.pi.infrastructus_ms.mappers;

import tn.esprit.pi.infrastructus_ms.entities.Infrastructure;
import tn.esprit.pi.infrastructus_ms.entities.Reservation;
import tn.esprit.pi.infrastructus_ms.repositories.InfrastructureRepository;
import org.mapstruct.*;
import org.mapstruct.factory.Mappers;
import org.springframework.beans.factory.annotation.Autowired;
import tn.starter.shared.common.dto.InfrastructureDTO;
import tn.starter.shared.common.dto.ReservationDTO;
import tn.starter.shared.common.mappers.GenericMapper;

import java.util.List;

@Mapper(componentModel = "spring", uses = {})
public interface ReservationMapper  extends GenericMapper<ReservationDTO, Reservation> {

   // @Mapping(target = "reservation", ignore = true)
    public abstract void updateEntityFromDto(ReservationDTO dto, @MappingTarget Reservation entity);
}