package tn.esprit.pi.sponsorms.services;

import tn.starter.shared.common.dto.EventDTO;

public interface IEventInterface {
	EventDTO addEvent(EventDTO event);
	EventDTO getEventById(String eventId);
}
