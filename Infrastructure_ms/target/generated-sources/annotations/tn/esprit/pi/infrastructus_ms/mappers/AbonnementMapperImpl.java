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
    date = "2025-05-26T22:47:31+0100",
    comments = "version: 1.5.5.Final, compiler: javac, environment: Java 17.0.8 (Oracle Corporation)"
)
@Component
public class AbonnementMapperImpl implements AbonnementMapper {

    @Override
    public Abonnement toEntity(AbonnementDTO arg0) {
        if ( arg0 == null ) {
            return null;
        }

        Abonnement abonnement = new Abonnement();

        abonnement.setUserId( arg0.userId() );
        abonnement.setStartDate( arg0.startDate() );
        abonnement.setEndDate( arg0.endDate() );
        abonnement.setType( arg0.type() );

        return abonnement;
    }

    @Override
    public AbonnementDTO toDto(Abonnement arg0) {
        if ( arg0 == null ) {
            return null;
        }

        long id = 0L;
        String userId = null;
        LocalDate startDate = null;
        LocalDate endDate = null;
        AbonnementType type = null;

        id = arg0.getId();
        userId = arg0.getUserId();
        startDate = arg0.getStartDate();
        endDate = arg0.getEndDate();
        type = arg0.getType();

        AbonnementDTO abonnementDTO = new AbonnementDTO( id, userId, startDate, endDate, type );

        return abonnementDTO;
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

        entity.setUserId( dto.userId() );
        entity.setStartDate( dto.startDate() );
        entity.setEndDate( dto.endDate() );
        entity.setType( dto.type() );
    }
}
