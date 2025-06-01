package tn.esprit.pi.sponsorms.mappers;

import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;
import tn.esprit.pi.sponsorms.entities.Notification;
import tn.starter.shared.common.dto.NotificationDTO;
import tn.starter.shared.common.mappers.GenericMapper;

@Mapper(componentModel = "spring")
public interface NotificationMapper extends GenericMapper<NotificationDTO, Notification> {
	void updateEntityFromDto(NotificationDTO dto, @MappingTarget Notification entity);
}
