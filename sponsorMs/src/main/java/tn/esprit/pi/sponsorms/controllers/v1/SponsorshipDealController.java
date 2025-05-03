package tn.esprit.pi.sponsorms.controllers.v1;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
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
	public ResponseEntity<SponsorshipDealDTO> cancelDeal(@PathVariable String dealId) {
		try {
			SponsorshipDealDTO result = sponsorshipDealService.cancelDeal(dealId);
			return ResponseEntity.ok(result);
		} catch (Exception e) {
			log.error("Error canceling deal: {}", dealId, e);
			return ResponseEntity.status(500).body(null); // Customize error handling
		}
	}

	@GetMapping("/sponsor/{sponsorId}")
	public ResponseEntity<List<SponsorshipDealDTO>> getDealsBySponsor(@PathVariable String sponsorId) {
		try {
			List<SponsorshipDealDTO> deals = sponsorshipDealService.getDealsBySponsor(sponsorId);
			if (deals.isEmpty()) {
				return ResponseEntity.noContent().build();
			}
			return ResponseEntity.ok(deals);
		} catch (Exception e) {
			log.error("Error fetching deals for sponsor: {}", sponsorId, e);
			return ResponseEntity.status(500).body(null);
		}
	}

	@GetMapping("/event/{eventId}")
	public ResponseEntity<List<SponsorshipDealDTO>> getDealsByOrganiserEvent(@PathVariable String eventId) {
		try {
			List<SponsorshipDealDTO> deals = sponsorshipDealService.getDealsByEvent(eventId);
			if (deals.isEmpty()) {
				return ResponseEntity.noContent().build();
			}
			return ResponseEntity.ok(deals);
		} catch (Exception e) {
			log.error("Error fetching deals for event: {}", eventId, e);
			return ResponseEntity.status(500).body(null);
		}
	}

	@GetMapping("/confirmed/{sponsorId}")
	public List<SponsorshipDealDTO> getConfirmedDealsBySponsor(@PathVariable String sponsorId) {
		return sponsorshipDealService.getPassedDealsBySponsor(sponsorId);
	}
}