package tn.esprit.pi.sponsorms.services;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import tn.starter.shared.common.dto.EventDTO;
import tn.starter.shared.mongo.services.IGenericService;

import java.util.List;

public interface IEventInterface extends IGenericService<EventDTO,String> {
	Page<EventDTO> getEvents(int page, int size);
	Page<EventDTO> getEvents(String sponsorId,int page, int size);
	List<EventDTO> getEvents(String sponsorId);
	List<EventDTO> getEvents();

}