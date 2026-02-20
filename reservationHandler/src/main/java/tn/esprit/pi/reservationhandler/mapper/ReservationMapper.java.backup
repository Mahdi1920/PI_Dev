package tn.esprit.pi.reservationhandler.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;
import tn.esprit.pi.reservationhandler.dto.ReservationResponse;
import tn.esprit.pi.reservationhandler.entities.Reservation;

@Mapper(componentModel = "spring")
public interface ReservationMapper {

    ReservationMapper INSTANCE = Mappers.getMapper(ReservationMapper.class);

    ReservationResponse toResponse(Reservation reservation);
}
