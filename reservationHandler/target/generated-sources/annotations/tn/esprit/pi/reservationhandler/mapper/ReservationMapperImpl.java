package tn.esprit.pi.reservationhandler.mapper;

import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;
import tn.esprit.pi.reservationhandler.dto.ReservationResponse;
import tn.esprit.pi.reservationhandler.entities.Reservation;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2025-06-29T14:42:00+0100",
    comments = "version: 1.6.3, compiler: javac, environment: Java 17.0.8 (Oracle Corporation)"
)
@Component
public class ReservationMapperImpl implements ReservationMapper {

    @Override
    public ReservationResponse toResponse(Reservation reservation) {
        if ( reservation == null ) {
            return null;
        }

        ReservationResponse reservationResponse = new ReservationResponse();

        reservationResponse.setId( reservation.getId() );
        reservationResponse.setEventId( reservation.getEventId() );
        reservationResponse.setUserId( reservation.getUserId() );
        reservationResponse.setSeatCount( reservation.getSeatCount() );
        reservationResponse.setStatus( reservation.getStatus() );
        reservationResponse.setCreatedAt( reservation.getCreatedAt() );
        reservationResponse.setUpdatedAt( reservation.getUpdatedAt() );
        reservationResponse.setUserEmail( reservation.getUserEmail() );
        reservationResponse.setEventName( reservation.getEventName() );
        reservationResponse.setEventDate( reservation.getEventDate() );
        reservationResponse.setTotalPrice( reservation.getTotalPrice() );

        return reservationResponse;
    }
}
