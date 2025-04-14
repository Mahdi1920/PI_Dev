package tn.esprit.pi.sponsorms.controllers.v1;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import tn.esprit.pi.sponsorms.services.ISponsorshipDealInterface;
import tn.starter.shared.common.dto.SponsorshipDealDTO;
import tn.starter.shared.mongo.controllers.GenericController;
import java.util.List;

@Slf4j
@RequiredArgsConstructor
@RestController
@RequestMapping("/api/v1/sponsorshipdeal")
public class SponsorshipDealController extends GenericController<SponsorshipDealDTO,String> {

	private final ISponsorshipDealInterface sponsorshipDealService;

	@PutMapping("/{dealId}/cancel")
	public SponsorshipDealDTO cancelDeal(@PathVariable String dealId) {
		return sponsorshipDealService.cancelDeal(dealId);
	}

	@GetMapping("/sponsor/{sponsorId}")
	public List<SponsorshipDealDTO> getDealsBySponsor(@PathVariable String sponsorId) {
		return sponsorshipDealService.getDealsBySponsor(sponsorId);
	}
	@GetMapping("/event/{eventId}")
	public List<SponsorshipDealDTO> getDealsByOrganiserEvent(@PathVariable String eventId) {
		return sponsorshipDealService.getDealsByEvent(eventId);
	}
}