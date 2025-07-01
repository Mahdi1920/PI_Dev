package tn.esprit.pi.infrastructus_ms.mappers;

import tn.esprit.pi.infrastructus_ms.entities.Reservation;
import org.mapstruct.*;
import tn.starter.shared.common.dto.ReservationDTO;
import tn.starter.shared.common.mappers.GenericMapper;


@Mapper(componentModel = "spring", uses = {})
public interface ReservationMapper  extends GenericMapper<ReservationDTO, Reservation> {

   // @Mapping(target = "reservation", ignore = true)
   void updateEntityFromDto(ReservationDTO dto, @MappingTarget Reservation entity);
}