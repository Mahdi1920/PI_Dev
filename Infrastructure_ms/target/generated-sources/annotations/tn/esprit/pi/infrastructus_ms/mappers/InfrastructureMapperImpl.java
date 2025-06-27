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
import tn.starter.shared.common.dto.InfrastructureDTO;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2025-06-25T00:23:49+0100",
    comments = "version: 1.5.5.Final, compiler: Eclipse JDT (IDE) 3.42.0.v20250514-1000, environment: Java 21.0.7 (Eclipse Adoptium)"
)
@Component
public class InfrastructureMapperImpl implements InfrastructureMapper {

    private final DatatypeFactory datatypeFactory;

    public InfrastructureMapperImpl() {
        try {
            datatypeFactory = DatatypeFactory.newInstance();
        }
        catch ( DatatypeConfigurationException ex ) {
            throw new RuntimeException( ex );
        }
    }

    @Override
    public InfrastructureDTO toDto(Infrastructure arg0) {
        if ( arg0 == null ) {
            return null;
        }

        Long id = null;
        String nom = null;
        String type = null;
        String localisation = null;
        Boolean disponible = null;
        LocalDateTime createdAt = null;
        LocalDateTime updatedAt = null;

        id = arg0.getId();
        nom = arg0.getNom();
        type = arg0.getType();
        localisation = arg0.getLocalisation();
        disponible = arg0.getDisponible();
        createdAt = xmlGregorianCalendarToLocalDateTime( localDateToXmlGregorianCalendar( arg0.getCreatedAt() ) );
        updatedAt = xmlGregorianCalendarToLocalDateTime( localDateToXmlGregorianCalendar( arg0.getUpdatedAt() ) );

        InfrastructureDTO infrastructureDTO = new InfrastructureDTO( id, nom, type, localisation, disponible, createdAt, updatedAt );

        return infrastructureDTO;
    }

    @Override
    public Infrastructure toEntity(InfrastructureDTO arg0) {
        if ( arg0 == null ) {
            return null;
        }

        Infrastructure.InfrastructureBuilder infrastructure = Infrastructure.builder();

        infrastructure.disponible( arg0.disponible() );
        infrastructure.localisation( arg0.localisation() );
        infrastructure.nom( arg0.nom() );
        infrastructure.type( arg0.type() );

        return infrastructure.build();
    }

    @Override
    public List<InfrastructureDTO> toListDto(List<Infrastructure> arg0) {
        if ( arg0 == null ) {
            return null;
        }

        List<InfrastructureDTO> list = new ArrayList<InfrastructureDTO>( arg0.size() );
        for ( Infrastructure infrastructure : arg0 ) {
            list.add( toDto( infrastructure ) );
        }

        return list;
    }

    @Override
    public void updateEntityFromDto(InfrastructureDTO dto, Infrastructure entity) {
        if ( dto == null ) {
            return;
        }

        entity.setCreatedAt( xmlGregorianCalendarToLocalDate( localDateTimeToXmlGregorianCalendar( dto.createdAt() ) ) );
        entity.setUpdatedAt( xmlGregorianCalendarToLocalDate( localDateTimeToXmlGregorianCalendar( dto.updatedAt() ) ) );
        entity.setDisponible( dto.disponible() );
        entity.setLocalisation( dto.localisation() );
        entity.setNom( dto.nom() );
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
