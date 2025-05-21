package tn.esprit.pi.sponsorms.services;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import tn.esprit.pi.sponsorms.entities.Event;
import tn.esprit.pi.sponsorms.entities.SponsorshipDeal;
import tn.esprit.pi.sponsorms.exceptions.SponsorshipNotFoundException;
import tn.esprit.pi.sponsorms.mappers.EventMapper;
import tn.esprit.pi.sponsorms.repositories.EventRepository;
import tn.esprit.pi.sponsorms.repositories.SponsorshipDealRepository;
import tn.starter.shared.common.dto.EventDTO;
import tn.starter.shared.common.dto.SponsorshipDealDTO;
import tn.starter.shared.common.enums.SponsorsheapDealStatus;
import tn.starter.shared.common.utils.KeycloakUtils;
import tn.starter.shared.mongo.services.IGenericServiceImpl;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Slf4j
@Service
@RequiredArgsConstructor
public class IEventServiceImpl extends IGenericServiceImpl<EventDTO, Event,String> implements IEventInterface {
	private final EventRepository eventRepository;
	private final EventMapper eventMapper;

	@Override
	public List<EventDTO> getEvents(String sponsorId) {
		LocalDateTime today = LocalDateTime.now();
		return eventMapper.toListDto(eventRepository.findByStartDateAfterAndSponsorsNotContains(today,sponsorId));
	}

	@Override
	public List<EventDTO> getEvents() {
		LocalDateTime today = LocalDateTime.now();
		return eventMapper.toListDto(eventRepository.findByStartDateAfter(today));
	}

	@Override
	public Page<EventDTO> getEvents(int page, int size) {
		Pageable pageable = PageRequest.of(page, size, Sort.by(Sort.Direction.DESC, "startDate"));
		LocalDateTime today = LocalDateTime.now();
		return eventRepository.findByStartDateAfter(today, pageable)
				.map(eventMapper::toDto);
	}
	@Override
	public Page<EventDTO> getEvents(String sponsorId,int page, int size) {
		Pageable pageable = PageRequest.of(page, size, Sort.by(Sort.Direction.DESC, "startDate"));
		LocalDateTime today = LocalDateTime.now();
		return eventRepository.findByStartDateAfterAndSponsorsNotContains(today,sponsorId, pageable)
				.map(eventMapper::toDto);
	}


}