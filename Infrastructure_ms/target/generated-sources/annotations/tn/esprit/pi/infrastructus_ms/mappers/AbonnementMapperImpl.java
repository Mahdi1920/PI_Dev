package tn.esprit.pi.infrastructus_ms.mappers;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;
import tn.esprit.pi.infrastructus_ms.entities.Abonnement;
import tn.starter.shared.common.dto.AbonnementDTO;
import tn.starter.shared.common.enumes.AbonnementType;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2025-05-26T20:17:25+0100",
    comments = "version: 1.5.5.Final, compiler: javac, environment: Java 17.0.8 (Oracle Corporation)"
)
@Component
public class AbonnementMapperImpl implements AbonnementMapper {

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
    public AbonnementDTO toDto(Abonnement entity) {
        if ( entity == null ) {
            return null;
        }

        long id = 0L;
        String userId = null;
        LocalDate startDate = null;
        LocalDate endDate = null;
        AbonnementType type = null;

        id = entity.getId();
        userId = entity.getUserId();
        startDate = entity.getStartDate();
        endDate = entity.getEndDate();
        type = entity.getType();

        AbonnementDTO abonnementDTO = new AbonnementDTO( id, userId, startDate, endDate, type );

        return abonnementDTO;
    }

    @Override
    public Abonnement toEntity(AbonnementDTO dto) {
        if ( dto == null ) {
            return null;
        }

        Abonnement abonnement = new Abonnement();

        abonnement.setUserId( dto.userId() );
        abonnement.setStartDate( dto.startDate() );
        abonnement.setEndDate( dto.endDate() );
        abonnement.setType( dto.type() );

        return abonnement;
    }

    @Override
    public void updateEntityFromDto(AbonnementDTO dto, Abonnement entity) {
        if ( dto == null ) {
            return;
        }

        entity.setUserId( dto.userId() );
        entity.setStartDate( dto.startDate() );
        entity.setEndDate( dto.endDate() );
        entity.setType( dto.type() );
    }
}
