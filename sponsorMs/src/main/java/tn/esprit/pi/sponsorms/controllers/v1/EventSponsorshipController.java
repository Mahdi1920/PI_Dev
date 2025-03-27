package tn.esprit.pi.sponsorms.controllers.v1;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import tn.starter.shared.common.dto.EventSponsorshipDTO;
import tn.starter.shared.mongo.controllers.GenericController;

@RequiredArgsConstructor
@RestController
@RequestMapping("/api/v1/eventsponsorship/")
public class EventSponsorshipController extends GenericController<EventSponsorshipDTO,String> {
}
