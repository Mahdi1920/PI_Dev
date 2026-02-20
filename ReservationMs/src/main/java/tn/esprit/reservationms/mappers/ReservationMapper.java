package tn.esprit.reservationms.mappers;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import tn.esprit.reservationms.entities.Reservation;
import tn.starter.shared.common.dto.ReservationDTO;
import tn.starter.shared.common.mappers.GenericMapper;

@Mapper(componentModel = "spring")
public interface ReservationMapper extends GenericMapper<Reservation, ReservationDTO> {
	@Mapping(target = "id")
	void updateEntityFromDto(ReservationDTO dto, @MappingTarget Reservation entity);
}
