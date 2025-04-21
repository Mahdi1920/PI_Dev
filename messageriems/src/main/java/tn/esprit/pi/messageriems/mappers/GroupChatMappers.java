package tn.esprit.pi.messageriems.mappers;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import org.mapstruct.Mapper;
import tn.esprit.pi.messageriems.entities.GroupChat;
import tn.starter.shared.common.dto.GroupChatDTO;
import tn.starter.shared.common.mappers.GenericMapper;

@Mapper(componentModel = "spring")
public interface GroupChatMappers extends GenericMapper<GroupChatDTO, GroupChat> {
    @Mapping(target = "id", ignore = true)
    void updateEntityFromDto(GroupChatDTO dto, @MappingTarget GroupChat entity);
}
