package tn.esprit.pi.sponsorms.controllers;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import tn.esprit.pi.sponsorms.entities.Event;
import tn.esprit.pi.sponsorms.entities.SponsorshipDeal;
import tn.esprit.pi.sponsorms.repositories.EventRepository;
import tn.esprit.pi.sponsorms.repositories.SponsorshipDealRepository;
import tn.esprit.pi.sponsorms.services.IEventInterface;
import tn.starter.shared.common.enums.SponsorsheapDealStatus;

@Controller
@RequestMapping("/api/deal")
@RequiredArgsConstructor
public class ConfirmDealController {

	private final IEventInterface eventService;
	private final SponsorshipDealRepository dealRepository;
	private final EventRepository eventRepository;

	@GetMapping("/deal-confirmation")
	public String dealConfirmation(@RequestParam("dealId") String dealId, Model model) {
		// Pass the dealId to the Thymeleaf template
		SponsorshipDeal deal = dealRepository.findById(dealId).orElseThrow(() -> new IllegalArgumentException("Deal not found"));
		Event event = eventRepository.findById(deal.getEventId()).orElseThrow(() -> new IllegalArgumentException("Event not found"));
		if(!deal.getStatus().equals(SponsorsheapDealStatus.PENDING)){
			model.addAttribute("dealActionDone", true);
		}else{
			model.addAttribute("dealActionDone", false);
		}
		if(deal.getStatus().equals(SponsorsheapDealStatus.CONFIRMED)){
			model.addAttribute("messageType", "success");
			model.addAttribute("message", "Deal confirmed successfully!");
		}
		if(deal.getStatus().equals(SponsorsheapDealStatus.REJECTED)){
			model.addAttribute("message", "Deal rejected.");
			model.addAttribute("messageType", "error");
		}
		model.addAttribute("dealId", dealId);
		model.addAttribute("title", event.getTitle());

		return "deal-confirmation";  // This should match your template name (deal-confirmation.html)
	}

	@PostMapping("/confirm")
	public String confirmDeal(@RequestParam("dealId") String dealId, Model model) {
		SponsorshipDeal deal = dealRepository.findById(dealId).orElseThrow(() -> new IllegalArgumentException("Deal not found"));
		Event event = eventRepository.findById(deal.getEventId()).orElseThrow(() -> new IllegalArgumentException("Event not found"));
		eventService.confirmDeal(dealId); // update DB
		model.addAttribute("message", "Deal confirmed successfully!");
		model.addAttribute("messageType", "success");
		model.addAttribute("dealId", dealId);
		model.addAttribute("title", event.getTitle());
		model.addAttribute("dealActionDone", true);
		return "deal-confirmation";
	}

	@PostMapping("/reject")
	public String rejectDeal(@RequestParam("dealId") String dealId, Model model) {
		SponsorshipDeal deal = dealRepository.findById(dealId).orElseThrow(() -> new IllegalArgumentException("Deal not found"));
		Event event = eventRepository.findById(deal.getEventId()).orElseThrow(() -> new IllegalArgumentException("Event not found"));
		eventService.rejectDeal(dealId); // update DB
		model.addAttribute("message", "Deal rejected.");
		model.addAttribute("messageType", "error");
		model.addAttribute("dealId", dealId);
		model.addAttribute("title", event.getTitle());
		model.addAttribute("dealActionDone", true);
		return "deal-confirmation";
	}
}
