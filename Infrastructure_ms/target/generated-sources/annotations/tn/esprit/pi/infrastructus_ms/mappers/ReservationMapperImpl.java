package tn.esprit.pi.infrastructus_ms.mappers;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;
import tn.esprit.pi.infrastructus_ms.entities.Reservation;
import tn.starter.shared.common.dto.ReservationDTO;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2025-05-25T23:27:01+0100",
    comments = "version: 1.6.3, compiler: Eclipse JDT (IDE) 3.42.0.v20250514-1000, environment: Java 21.0.7 (Eclipse Adoptium)"
)
@Component
public class ReservationMapperImpl implements ReservationMapper {

    @Override
    public ReservationDTO toDto(Reservation arg0) {
        if ( arg0 == null ) {
            return null;
        }

        Long id = null;
        LocalDate startDate = null;
        LocalDate endDate = null;
        LocalDateTime reservationDate = null;
        String status = null;
        String userId = null;
        LocalDateTime createdAt = null;
        LocalDateTime updatedAt = null;

        id = arg0.getId();
        startDate = arg0.getStartDate();
        endDate = arg0.getEndDate();
        if ( arg0.getReservationDate() != null ) {
            reservationDate = arg0.getReservationDate().atStartOfDay();
        }
        status = arg0.getStatus();
        userId = arg0.getUserId();
        if ( arg0.getCreatedAt() != null ) {
            createdAt = arg0.getCreatedAt().atStartOfDay();
        }
        if ( arg0.getUpdatedAt() != null ) {
            updatedAt = arg0.getUpdatedAt().atStartOfDay();
        }

        Long infrastructureId = null;

        ReservationDTO reservationDTO = new ReservationDTO( id, startDate, endDate, reservationDate, status, userId, infrastructureId, createdAt, updatedAt );

        return reservationDTO;
    }

    @Override
    public Reservation toEntity(ReservationDTO arg0) {
        if ( arg0 == null ) {
            return null;
        }

        Reservation.ReservationBuilder reservation = Reservation.builder();

        reservation.endDate( arg0.endDate() );
        if ( arg0.reservationDate() != null ) {
            reservation.reservationDate( arg0.reservationDate().toLocalDate() );
        }
        reservation.startDate( arg0.startDate() );
        reservation.status( arg0.status() );
        reservation.userId( arg0.userId() );

        return reservation.build();
    }

    @Override
    public List<ReservationDTO> toListDto(List<Reservation> arg0) {
        if ( arg0 == null ) {
            return null;
        }

        List<ReservationDTO> list = new ArrayList<ReservationDTO>( arg0.size() );
        for ( Reservation reservation : arg0 ) {
            list.add( toDto( reservation ) );
        }

        return list;
    }

    @Override
    public void updateEntityFromDto(ReservationDTO dto, Reservation entity) {
        if ( dto == null ) {
            return;
        }

        if ( dto.createdAt() != null ) {
            entity.setCreatedAt( dto.createdAt().toLocalDate() );
        }
        else {
            entity.setCreatedAt( null );
        }
        if ( dto.updatedAt() != null ) {
            entity.setUpdatedAt( dto.updatedAt().toLocalDate() );
        }
        else {
            entity.setUpdatedAt( null );
        }
        entity.setEndDate( dto.endDate() );
        if ( dto.reservationDate() != null ) {
            entity.setReservationDate( dto.reservationDate().toLocalDate() );
        }
        else {
            entity.setReservationDate( null );
        }
        entity.setStartDate( dto.startDate() );
        entity.setStatus( dto.status() );
        entity.setUserId( dto.userId() );
    }
}
