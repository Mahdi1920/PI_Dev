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
    date = "2025-06-02T11:56:08+0100",
    comments = "version: 1.5.5.Final, compiler: Eclipse JDT (IDE) 3.42.0.v20250514-1000, environment: Java 21.0.7 (Eclipse Adoptium)"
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
    public ReservationDTO toDto(Reservation arg0) {
        if ( arg0 == null ) {
            return null;
        }

        Long id = null;
        LocalDate startDate = null;
        LocalDate endDate = null;
        LocalDateTime reservationDate = null;
        String status = null;
        String email = null;
        InfrastructureDTO infrastructure = null;
        LocalDateTime createdAt = null;
        LocalDateTime updatedAt = null;

        id = arg0.getId();
        startDate = arg0.getStartDate();
        endDate = arg0.getEndDate();
        reservationDate = xmlGregorianCalendarToLocalDateTime( localDateToXmlGregorianCalendar( arg0.getReservationDate() ) );
        status = arg0.getStatus();
        email = arg0.getEmail();
        infrastructure = infrastructureToInfrastructureDTO( arg0.getInfrastructure() );
        createdAt = xmlGregorianCalendarToLocalDateTime( localDateToXmlGregorianCalendar( arg0.getCreatedAt() ) );
        updatedAt = xmlGregorianCalendarToLocalDateTime( localDateToXmlGregorianCalendar( arg0.getUpdatedAt() ) );

        ReservationDTO reservationDTO = new ReservationDTO( id, startDate, endDate, reservationDate, status, email, infrastructure, createdAt, updatedAt );

        return reservationDTO;
    }

    @Override
    public Reservation toEntity(ReservationDTO arg0) {
        if ( arg0 == null ) {
            return null;
        }

        Reservation.ReservationBuilder reservation = Reservation.builder();

        reservation.email( arg0.email() );
        reservation.endDate( arg0.endDate() );
        reservation.infrastructure( infrastructureDTOToInfrastructure( arg0.infrastructure() ) );
        reservation.reservationDate( xmlGregorianCalendarToLocalDate( localDateTimeToXmlGregorianCalendar( arg0.reservationDate() ) ) );
        reservation.startDate( arg0.startDate() );
        reservation.status( arg0.status() );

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

        entity.setCreatedAt( xmlGregorianCalendarToLocalDate( localDateTimeToXmlGregorianCalendar( dto.createdAt() ) ) );
        entity.setUpdatedAt( xmlGregorianCalendarToLocalDate( localDateTimeToXmlGregorianCalendar( dto.updatedAt() ) ) );
        entity.setEmail( dto.email() );
        entity.setEndDate( dto.endDate() );
        if ( dto.infrastructure() != null ) {
            if ( entity.getInfrastructure() == null ) {
                entity.setInfrastructure( Infrastructure.builder().build() );
            }
            infrastructureDTOToInfrastructure1( dto.infrastructure(), entity.getInfrastructure() );
        }
        else {
            entity.setInfrastructure( null );
        }
        entity.setReservationDate( xmlGregorianCalendarToLocalDate( localDateTimeToXmlGregorianCalendar( dto.reservationDate() ) ) );
        entity.setStartDate( dto.startDate() );
        entity.setStatus( dto.status() );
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

    protected InfrastructureDTO infrastructureToInfrastructureDTO(Infrastructure infrastructure) {
        if ( infrastructure == null ) {
            return null;
        }

        Long id = null;
        String nom = null;
        String type = null;
        String localisation = null;
        Boolean disponible = null;
        LocalDateTime createdAt = null;
        LocalDateTime updatedAt = null;

        id = infrastructure.getId();
        nom = infrastructure.getNom();
        type = infrastructure.getType();
        localisation = infrastructure.getLocalisation();
        disponible = infrastructure.getDisponible();
        createdAt = xmlGregorianCalendarToLocalDateTime( localDateToXmlGregorianCalendar( infrastructure.getCreatedAt() ) );
        updatedAt = xmlGregorianCalendarToLocalDateTime( localDateToXmlGregorianCalendar( infrastructure.getUpdatedAt() ) );

        InfrastructureDTO infrastructureDTO = new InfrastructureDTO( id, nom, type, localisation, disponible, createdAt, updatedAt );

        return infrastructureDTO;
    }

    protected Infrastructure infrastructureDTOToInfrastructure(InfrastructureDTO infrastructureDTO) {
        if ( infrastructureDTO == null ) {
            return null;
        }

        Infrastructure.InfrastructureBuilder infrastructure = Infrastructure.builder();

        infrastructure.disponible( infrastructureDTO.disponible() );
        infrastructure.localisation( infrastructureDTO.localisation() );
        infrastructure.nom( infrastructureDTO.nom() );
        infrastructure.type( infrastructureDTO.type() );

        return infrastructure.build();
    }

    protected void infrastructureDTOToInfrastructure1(InfrastructureDTO infrastructureDTO, Infrastructure mappingTarget) {
        if ( infrastructureDTO == null ) {
            return;
        }

        mappingTarget.setCreatedAt( xmlGregorianCalendarToLocalDate( localDateTimeToXmlGregorianCalendar( infrastructureDTO.createdAt() ) ) );
        mappingTarget.setUpdatedAt( xmlGregorianCalendarToLocalDate( localDateTimeToXmlGregorianCalendar( infrastructureDTO.updatedAt() ) ) );
        mappingTarget.setDisponible( infrastructureDTO.disponible() );
        mappingTarget.setLocalisation( infrastructureDTO.localisation() );
        mappingTarget.setNom( infrastructureDTO.nom() );
        mappingTarget.setType( infrastructureDTO.type() );
    }
}
