package tn.esprit.pi.messageriems.mappers;
import tn.esprit.pi.messageriems.entities.Message;
import tn.starter.shared.common.dto.MessageDTO;
import tn.starter.shared.common.dto.PosteDTO;
import tn.starter.shared.common.mappers.GenericMapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import org.mapstruct.Mapper;
import java.util.List;
import java.util.Optional;
@Mapper(componentModel = "spring")
public interface MessageMappers extends GenericMapper<MessageDTO, Message> {
    @Mapping(target = "id", ignore = true)
    void updateEntityFromDto(PosteDTO dto, @MappingTarget Message entity);
}

