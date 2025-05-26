package tn.esprit.pi.infrastructus_ms.mappers;

import java.util.ArrayList;
import java.util.List;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;
import tn.esprit.pi.infrastructus_ms.entities.Infrastructure;
import tn.starter.shared.common.dto.InfrastructureDTO;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2025-05-26T20:39:10+0100",
    comments = "version: 1.5.5.Final, compiler: Eclipse JDT (IDE) 3.42.0.v20250514-1000, environment: Java 21.0.7 (Eclipse Adoptium)"
)
@Component
public class InfrastructureMapperImpl implements InfrastructureMapper {

    @Override
    public InfrastructureDTO toDto(Infrastructure arg0) {
        if ( arg0 == null ) {
            return null;
        }

        long id = 0L;
        String nom = null;
        String type = null;
        String localisation = null;
        Boolean disponible = null;

        id = arg0.getId();
        nom = arg0.getNom();
        type = arg0.getType();
        localisation = arg0.getLocalisation();
        disponible = arg0.getDisponible();

        InfrastructureDTO infrastructureDTO = new InfrastructureDTO( id, nom, type, localisation, disponible );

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

        entity.setDisponible( dto.disponible() );
        entity.setLocalisation( dto.localisation() );
        entity.setNom( dto.nom() );
        entity.setType( dto.type() );
    }
}
