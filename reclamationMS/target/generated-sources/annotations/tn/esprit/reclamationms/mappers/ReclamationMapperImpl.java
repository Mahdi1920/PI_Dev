package tn.esprit.reclamationms.mappers;

import java.util.ArrayList;
import java.util.List;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;
import tn.esprit.reclamationms.entities.Reclamation;
import tn.starter.shared.common.dto.ReclamationDTO;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2025-06-27T17:09:13+0100",
    comments = "version: 1.6.3, compiler: Eclipse JDT (IDE) 3.42.50.v20250624-0847, environment: Java 21.0.7 (Eclipse Adoptium)"
)
@Component
public class ReclamationMapperImpl implements ReclamationMapper {

    @Override
    public ReclamationDTO toDto(Reclamation arg0) {
        if ( arg0 == null ) {
            return null;
        }

        String id = null;
        String userid = null;
        String username = null;
        String content = null;

        id = arg0.getId();
        userid = arg0.getUserid();
        username = arg0.getUsername();
        content = arg0.getContent();

        ReclamationDTO reclamationDTO = new ReclamationDTO( id, userid, username, content );

        return reclamationDTO;
    }

    @Override
    public Reclamation toEntity(ReclamationDTO arg0) {
        if ( arg0 == null ) {
            return null;
        }

        Reclamation.ReclamationBuilder reclamation = Reclamation.builder();

        reclamation.content( arg0.content() );
        reclamation.userid( arg0.userid() );
        reclamation.username( arg0.username() );

        return reclamation.build();
    }

    @Override
    public List<ReclamationDTO> toListDto(List<Reclamation> arg0) {
        if ( arg0 == null ) {
            return null;
        }

        List<ReclamationDTO> list = new ArrayList<ReclamationDTO>( arg0.size() );
        for ( Reclamation reclamation : arg0 ) {
            list.add( toDto( reclamation ) );
        }

        return list;
    }

    @Override
    public void updateEntityFromDto(ReclamationDTO dto, Reclamation entity) {
        if ( dto == null ) {
            return;
        }

        entity.setContent( dto.content() );
        entity.setUserid( dto.userid() );
        entity.setUsername( dto.username() );
    }
}
