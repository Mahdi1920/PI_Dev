package tn.esprit.pi.messageriems.mappers;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import tn.esprit.pi.messageriems.entities.Notification;
import tn.starter.shared.common.dto.NotificationDTO;
import tn.starter.shared.common.mappers.GenericMapper;
@Mapper(componentModel = "spring")
public interface NotificationMappers extends GenericMapper<NotificationDTO, Notification> {
    @Mapping(target = "id", ignore = true)
    void updateEntityFromDto(NotificationDTO dto, @MappingTarget Notification entity);
}
