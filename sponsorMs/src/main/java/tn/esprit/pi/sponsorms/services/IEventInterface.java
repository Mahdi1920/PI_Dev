package tn.esprit.pi.sponsorms.services;

import tn.starter.shared.common.dto.EventDTO;
import tn.starter.shared.common.dto.SponsorshipDealDTO;
import tn.starter.shared.mongo.services.IGenericService;

public interface IEventInterface extends IGenericService<EventDTO,String> {
	EventDTO addEvent(EventDTO event);
	EventDTO getEventById(String eventId);
}
