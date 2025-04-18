package tn.esprit.pi.sponsorms.eventListeners;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.mongodb.core.mapping.event.AbstractMongoEventListener;
import org.springframework.data.mongodb.core.mapping.event.BeforeConvertEvent;
import org.springframework.data.mongodb.core.mapping.event.BeforeSaveEvent;
import org.springframework.stereotype.Component;
import tn.esprit.pi.sponsorms.entities.Event;
import tn.esprit.pi.sponsorms.mappers.EventMapper;
import tn.esprit.pi.sponsorms.repositories.EventRepository;
import tn.starter.shared.common.utils.KeycloakUtils;

@Slf4j
@Component
@RequiredArgsConstructor
public class EventEventListener extends AbstractMongoEventListener<Event> {
	private final EventRepository eventRepository;
	private final EventMapper eventMapper;
	private final KeycloakUtils keycloakUtils;

	@Override
	public void onBeforeConvert(BeforeConvertEvent<Event> eventListener) {
		Event event = eventListener.getSource();
		log.info("event before save : " + event);
		// Check if event already exists in DB
		if (event.getId() == null ) {
			event.setOrganizerName(keycloakUtils.getCurrentUserFirstName() + " " + keycloakUtils.getCurrentUserLastName());
			event.setOrganizerEmail(keycloakUtils.getCurrentUserEmail());
			event.setOrganizerId(keycloakUtils.getCurrentUserId());
			log.info("event after save : " + event);
		}
	}
}
