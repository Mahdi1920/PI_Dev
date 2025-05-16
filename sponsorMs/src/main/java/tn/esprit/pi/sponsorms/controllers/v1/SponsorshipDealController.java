package tn.esprit.pi.sponsorms.controllers.v1;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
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

	@PutMapping("/deal/{dealId}/confirm")
	public SponsorshipDealDTO confirmDeal(@PathVariable String dealId) {
		return sponsorshipDealService.confirmDeal(dealId);
	}

	@PutMapping("/deal/{dealId}/reject")
	public SponsorshipDealDTO rejectDeal(@PathVariable String dealId) {
		return sponsorshipDealService.rejectDeal(dealId);
	}


	@GetMapping("/sponsor/{sponsorId}")
	public ResponseEntity<Page<SponsorshipDealDTO>> getDealsBySponsor(@PathVariable String sponsorId, @RequestParam(defaultValue = "0") int page, @RequestParam(defaultValue = "10") int size) {
		Pageable pageable = PageRequest.of(page, size, Sort.by(Sort.Direction.DESC, "startDate"));
		Page<SponsorshipDealDTO> deals = sponsorshipDealService.getDealsBySponsor(sponsorId, pageable);
		return ResponseEntity.ok(deals);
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

	@GetMapping("/ended/{sponsorId}")
	public ResponseEntity<Page<SponsorshipDealDTO>> getPassedDealsBySponsor(@PathVariable String sponsorId,@RequestParam(defaultValue = "0") int page, @RequestParam(defaultValue = "10") int size) {
		Pageable pageable = PageRequest.of(page, size, Sort.by(Sort.Direction.DESC, "startDate"));
		Page<SponsorshipDealDTO> deals = sponsorshipDealService.getPassedDealsBySponsor(sponsorId, pageable);
		return ResponseEntity.ok(deals);
	}

	@GetMapping("/coming")
	public List<SponsorshipDealDTO> getConfirmedDealsBySponsor() {
		return sponsorshipDealService.getConfirmedStartedDeals();
	}

	@PutMapping("/event/{sponsorshipId}/sponsorship")
	public SponsorshipDealDTO sponsorshipEvent(@PathVariable String sponsorshipId) {
		return sponsorshipDealService.sponsorshipEventWithDiscount(sponsorshipId);
	}

	@GetMapping("/{eventId}")
	public ResponseEntity<Page<SponsorshipDealDTO>> getDealsWithoutSponsor(@PathVariable String eventId,@RequestParam(defaultValue = "0") int page, @RequestParam(defaultValue = "10") int size) {
		Pageable pageable = PageRequest.of(page, size, Sort.by(Sort.Direction.DESC, "startDate"));
		Page<SponsorshipDealDTO> deals = sponsorshipDealService.getDealsWithoutSponsor(eventId, pageable);
		return ResponseEntity.ok(deals);
	}

	@PostMapping("/discount")
	public SponsorshipDealDTO discountDealByPackage(@RequestBody SponsorshipDealDTO deal) {
		return sponsorshipDealService.discountDealByPackage(deal);
	}
}