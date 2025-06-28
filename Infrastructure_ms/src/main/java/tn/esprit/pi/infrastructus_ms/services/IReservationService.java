package tn.esprit.pi.infrastructus_ms.services;

import tn.starter.shared.common.dto.ReservationDTO;
import tn.starter.shared.common.dto.ReservedDatesDTO;
import tn.starter.shared.jpa.services.IGenericService;

import java.util.List;

public interface IReservationService extends IGenericService<ReservationDTO, Long> {
    List<ReservedDatesDTO> getReservedDates(Long infrastructureId);
}
