package tn.esprit.pi.sponsorms.services;

import tn.esprit.pi.sponsorms.entities.SponsorshipDeal;
import tn.starter.shared.common.dto.EventDTO;
import tn.starter.shared.mongo.services.IGenericService;

public interface IEventInterface extends IGenericService<EventDTO,String> {
	EventDTO addEvent(EventDTO event);
	EventDTO getEventById(String eventId);
	boolean confirmDeal(String dealId);
	boolean rejectDeal(String dealId);
}