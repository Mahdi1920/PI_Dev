package tn.esprit.pi.sponsorms.controllers.v1;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.pi.sponsorms.services.ISponsorshipDealInterface;
import tn.starter.shared.common.dto.SponsorshipDealDTO;
import tn.starter.shared.mongo.controllers.GenericController;

import java.util.List;

@RequiredArgsConstructor
@RestController
@RequestMapping("/api/v1/sponsorshipdeal/")
public class SponsorshipDealController extends GenericController<SponsorshipDealDTO,String> {
	private final ISponsorshipDealInterface sponsorshipDealService;

	// Create a new sponsorship deal
	@PostMapping
	public SponsorshipDealDTO createSponsorshipDeal(@RequestBody SponsorshipDealDTO sponsorshipDealDTO) {
		return sponsorshipDealService.createDeal(sponsorshipDealDTO);
	}

	// Get all deals by sponsor ID
	@GetMapping("/sponsor/{sponsorId}")
	public List<SponsorshipDealDTO> getSponsorDeals(@PathVariable String sponsorId) {
		return sponsorshipDealService.getDealsBySponsor(sponsorId);
	}

	// Update a sponsorship deal by ID
	@PutMapping("/{id}")
	public SponsorshipDealDTO updateSponsorshipDeal(@RequestBody SponsorshipDealDTO sponsorshipDealDTO) {
		return sponsorshipDealService.updateDeal(sponsorshipDealDTO);
	}

	// Delete a sponsorship deal by ID
	@DeleteMapping("/{id}")
	public void deleteSponsorshipDeal(@PathVariable String id) {
		sponsorshipDealService.deleteDeal(id);
	}

}
