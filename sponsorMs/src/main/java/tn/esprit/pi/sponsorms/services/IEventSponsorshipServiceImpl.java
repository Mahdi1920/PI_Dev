package tn.esprit.pi.sponsorms.services;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import tn.esprit.pi.sponsorms.entities.EventSponsorship;
import tn.starter.shared.common.dto.EventSponsorshipDTO;
import tn.starter.shared.mongo.services.IGenericService;
import tn.starter.shared.mongo.services.IGenericServiceImpl;

@Service
@RequiredArgsConstructor
public class IEventSponsorshipServiceImpl extends IGenericServiceImpl<EventSponsorshipDTO, EventSponsorship,String> implements IGenericService<EventSponsorshipDTO, String> {
}
