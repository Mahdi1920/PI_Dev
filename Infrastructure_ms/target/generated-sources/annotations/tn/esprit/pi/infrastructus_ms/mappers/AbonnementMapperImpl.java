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
import tn.esprit.pi.infrastructus_ms.entities.Abonnement;
import tn.starter.shared.common.dto.AbonnementDTO;
import tn.starter.shared.common.enumes.AbonnementType;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2025-06-02T11:56:07+0100",
    comments = "version: 1.5.5.Final, compiler: Eclipse JDT (IDE) 3.42.0.v20250514-1000, environment: Java 21.0.7 (Eclipse Adoptium)"
)
@Component
public class AbonnementMapperImpl implements AbonnementMapper {

    private final DatatypeFactory datatypeFactory;

    public AbonnementMapperImpl() {
        try {
            datatypeFactory = DatatypeFactory.newInstance();
        }
        catch ( DatatypeConfigurationException ex ) {
            throw new RuntimeException( ex );
        }
    }

    @Override
    public AbonnementDTO toDto(Abonnement arg0) {
        if ( arg0 == null ) {
            return null;
        }

        Long id = null;
        String email = null;
        LocalDate startDate = null;
        LocalDate endDate = null;
        AbonnementType type = null;
        LocalDateTime createdAt = null;
        LocalDateTime updatedAt = null;

        id = arg0.getId();
        email = arg0.getEmail();
        startDate = arg0.getStartDate();
        endDate = arg0.getEndDate();
        type = arg0.getType();
        createdAt = xmlGregorianCalendarToLocalDateTime( localDateToXmlGregorianCalendar( arg0.getCreatedAt() ) );
        updatedAt = xmlGregorianCalendarToLocalDateTime( localDateToXmlGregorianCalendar( arg0.getUpdatedAt() ) );

        AbonnementDTO abonnementDTO = new AbonnementDTO( id, email, startDate, endDate, type, createdAt, updatedAt );

        return abonnementDTO;
    }

    @Override
    public Abonnement toEntity(AbonnementDTO arg0) {
        if ( arg0 == null ) {
            return null;
        }

        Abonnement abonnement = new Abonnement();

        abonnement.setCreatedAt( xmlGregorianCalendarToLocalDate( localDateTimeToXmlGregorianCalendar( arg0.createdAt() ) ) );
        abonnement.setUpdatedAt( xmlGregorianCalendarToLocalDate( localDateTimeToXmlGregorianCalendar( arg0.updatedAt() ) ) );
        abonnement.setEmail( arg0.email() );
        abonnement.setEndDate( arg0.endDate() );
        abonnement.setStartDate( arg0.startDate() );
        abonnement.setType( arg0.type() );

        return abonnement;
    }

    @Override
    public List<AbonnementDTO> toListDto(List<Abonnement> arg0) {
        if ( arg0 == null ) {
            return null;
        }

        List<AbonnementDTO> list = new ArrayList<AbonnementDTO>( arg0.size() );
        for ( Abonnement abonnement : arg0 ) {
            list.add( toDto( abonnement ) );
        }

        return list;
    }

    @Override
    public void updateEntityFromDto(AbonnementDTO dto, Abonnement entity) {
        if ( dto == null ) {
            return;
        }

        entity.setCreatedAt( xmlGregorianCalendarToLocalDate( localDateTimeToXmlGregorianCalendar( dto.createdAt() ) ) );
        entity.setUpdatedAt( xmlGregorianCalendarToLocalDate( localDateTimeToXmlGregorianCalendar( dto.updatedAt() ) ) );
        entity.setEmail( dto.email() );
        entity.setEndDate( dto.endDate() );
        entity.setStartDate( dto.startDate() );
        entity.setType( dto.type() );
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
}
