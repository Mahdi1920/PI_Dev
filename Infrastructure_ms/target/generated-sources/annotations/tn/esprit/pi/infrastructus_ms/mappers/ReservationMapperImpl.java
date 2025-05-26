package tn.esprit.pi.infrastructus_ms.mappers;

import java.time.Duration;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.temporal.ChronoField;
import java.util.ArrayList;
import java.util.List;
import javax.annotation.processing.Generated;
import javax.xml.datatype.DatatypeConfigurationException;
import javax.xml.datatype.DatatypeConstants;
import javax.xml.datatype.DatatypeFactory;
import javax.xml.datatype.XMLGregorianCalendar;
import org.springframework.stereotype.Component;
import tn.esprit.pi.infrastructus_ms.entities.Infrastructure;
import tn.esprit.pi.infrastructus_ms.entities.Reservation;
import tn.starter.shared.common.dto.InfrastructureDTO;
import tn.starter.shared.common.dto.ReservationDTO;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2025-05-26T22:47:32+0100",
    comments = "version: 1.5.5.Final, compiler: javac, environment: Java 17.0.8 (Oracle Corporation)"
)
@Component
public class ReservationMapperImpl implements ReservationMapper {

    private final DatatypeFactory datatypeFactory;

    public ReservationMapperImpl() {
        try {
            datatypeFactory = DatatypeFactory.newInstance();
        }
        catch ( DatatypeConfigurationException ex ) {
            throw new RuntimeException( ex );
        }
    }

    @Override
    public Reservation toEntity(ReservationDTO arg0) {
        if ( arg0 == null ) {
            return null;
        }

        Reservation.ReservationBuilder reservation = Reservation.builder();

        reservation.reservationDate( xmlGregorianCalendarToLocalDate( localDateTimeToXmlGregorianCalendar( arg0.reservationDate() ) ) );
        reservation.userId( arg0.userId() );
        reservation.startDate( arg0.startDate() );
        reservation.endDate( arg0.endDate() );
        reservation.status( arg0.status() );
        reservation.infrastructure( infrastructureDTOToInfrastructure( arg0.infrastructure() ) );

        return reservation.build();
    }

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
        InfrastructureDTO infrastructure = null;
        LocalDateTime createdAt = null;
        LocalDateTime updatedAt = null;

        id = arg0.getId();
        startDate = arg0.getStartDate();
        endDate = arg0.getEndDate();
        reservationDate = xmlGregorianCalendarToLocalDateTime( localDateToXmlGregorianCalendar( arg0.getReservationDate() ) );
        status = arg0.getStatus();
        userId = arg0.getUserId();
        infrastructure = infrastructureToInfrastructureDTO( arg0.getInfrastructure() );
        createdAt = xmlGregorianCalendarToLocalDateTime( localDateToXmlGregorianCalendar( arg0.getCreatedAt() ) );
        updatedAt = xmlGregorianCalendarToLocalDateTime( localDateToXmlGregorianCalendar( arg0.getUpdatedAt() ) );

        ReservationDTO reservationDTO = new ReservationDTO( id, startDate, endDate, reservationDate, status, userId, infrastructure, createdAt, updatedAt );

        return reservationDTO;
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

        entity.setCreatedAt( xmlGregorianCalendarToLocalDate( localDateTimeToXmlGregorianCalendar( dto.createdAt() ) ) );
        entity.setUpdatedAt( xmlGregorianCalendarToLocalDate( localDateTimeToXmlGregorianCalendar( dto.updatedAt() ) ) );
        entity.setReservationDate( xmlGregorianCalendarToLocalDate( localDateTimeToXmlGregorianCalendar( dto.reservationDate() ) ) );
        entity.setUserId( dto.userId() );
        entity.setStartDate( dto.startDate() );
        entity.setEndDate( dto.endDate() );
        entity.setStatus( dto.status() );
        if ( dto.infrastructure() != null ) {
            if ( entity.getInfrastructure() == null ) {
                entity.setInfrastructure( Infrastructure.builder().build() );
            }
            infrastructureDTOToInfrastructure1( dto.infrastructure(), entity.getInfrastructure() );
        }
        else {
            entity.setInfrastructure( null );
        }
    }

    private XMLGregorianCalendar localDateToXmlGregorianCalendar( LocalDate localDate ) {
        if ( localDate == null ) {
            return null;
        }

        return datatypeFactory.newXMLGregorianCalendarDate(
            localDate.getYear(),
            localDate.getMonthValue(),
            localDate.getDayOfMonth(),
            DatatypeConstants.FIELD_UNDEFINED );
    }

    private XMLGregorianCalendar localDateTimeToXmlGregorianCalendar( LocalDateTime localDateTime ) {
        if ( localDateTime == null ) {
            return null;
        }

        return datatypeFactory.newXMLGregorianCalendar(
            localDateTime.getYear(),
            localDateTime.getMonthValue(),
            localDateTime.getDayOfMonth(),
            localDateTime.getHour(),
            localDateTime.getMinute(),
            localDateTime.getSecond(),
            localDateTime.get( ChronoField.MILLI_OF_SECOND ),
            DatatypeConstants.FIELD_UNDEFINED );
    }

    private static LocalDate xmlGregorianCalendarToLocalDate( XMLGregorianCalendar xcal ) {
        if ( xcal == null ) {
            return null;
        }

        return LocalDate.of( xcal.getYear(), xcal.getMonth(), xcal.getDay() );
    }

    private static LocalDateTime xmlGregorianCalendarToLocalDateTime( XMLGregorianCalendar xcal ) {
        if ( xcal == null ) {
            return null;
        }

        if ( xcal.getYear() != DatatypeConstants.FIELD_UNDEFINED
            && xcal.getMonth() != DatatypeConstants.FIELD_UNDEFINED
            && xcal.getDay() != DatatypeConstants.FIELD_UNDEFINED
            && xcal.getHour() != DatatypeConstants.FIELD_UNDEFINED
            && xcal.getMinute() != DatatypeConstants.FIELD_UNDEFINED
        ) {
            if ( xcal.getSecond() != DatatypeConstants.FIELD_UNDEFINED
                && xcal.getMillisecond() != DatatypeConstants.FIELD_UNDEFINED ) {
                return LocalDateTime.of(
                    xcal.getYear(),
                    xcal.getMonth(),
                    xcal.getDay(),
                    xcal.getHour(),
                    xcal.getMinute(),
                    xcal.getSecond(),
                    Duration.ofMillis( xcal.getMillisecond() ).getNano()
                );
            }
            else if ( xcal.getSecond() != DatatypeConstants.FIELD_UNDEFINED ) {
                return LocalDateTime.of(
                    xcal.getYear(),
                    xcal.getMonth(),
                    xcal.getDay(),
                    xcal.getHour(),
                    xcal.getMinute(),
                    xcal.getSecond()
                );
            }
            else {
                return LocalDateTime.of(
                    xcal.getYear(),
                    xcal.getMonth(),
                    xcal.getDay(),
                    xcal.getHour(),
                    xcal.getMinute()
                );
            }
        }
        return null;
    }

    protected Infrastructure infrastructureDTOToInfrastructure(InfrastructureDTO infrastructureDTO) {
        if ( infrastructureDTO == null ) {
            return null;
        }

        Infrastructure.InfrastructureBuilder infrastructure = Infrastructure.builder();

        infrastructure.nom( infrastructureDTO.nom() );
        infrastructure.type( infrastructureDTO.type() );
        infrastructure.localisation( infrastructureDTO.localisation() );
        infrastructure.disponible( infrastructureDTO.disponible() );

        return infrastructure.build();
    }

    protected InfrastructureDTO infrastructureToInfrastructureDTO(Infrastructure infrastructure) {
        if ( infrastructure == null ) {
            return null;
        }

        long id = 0L;
        String nom = null;
        String type = null;
        String localisation = null;
        Boolean disponible = null;

        id = infrastructure.getId();
        nom = infrastructure.getNom();
        type = infrastructure.getType();
        localisation = infrastructure.getLocalisation();
        disponible = infrastructure.getDisponible();

        InfrastructureDTO infrastructureDTO = new InfrastructureDTO( id, nom, type, localisation, disponible );

        return infrastructureDTO;
    }

    protected void infrastructureDTOToInfrastructure1(InfrastructureDTO infrastructureDTO, Infrastructure mappingTarget) {
        if ( infrastructureDTO == null ) {
            return;
        }

        mappingTarget.setNom( infrastructureDTO.nom() );
        mappingTarget.setType( infrastructureDTO.type() );
        mappingTarget.setLocalisation( infrastructureDTO.localisation() );
        mappingTarget.setDisponible( infrastructureDTO.disponible() );
    }
}
