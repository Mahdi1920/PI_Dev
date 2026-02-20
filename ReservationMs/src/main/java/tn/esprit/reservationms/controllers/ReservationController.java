package tn.esprit.reservationms.controllers;


import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.reservationms.entities.Reservation;
import tn.esprit.reservationms.services.IReservationService;
import tn.starter.shared.common.dto.ReservationDTO;
import tn.starter.shared.jpa.controllers.GenericController;

@RequiredArgsConstructor
@RestController
@RequestMapping("/api")
public class ReservationController extends GenericController<ReservationDTO, Long> {

	private final IReservationService reservationService;

	@PostMapping("/entity")
	public Reservation addReservation(@RequestBody Reservation Reservation) {
		return reservationService.addReservation(Reservation);
	}

	@PostMapping("/entity1")
	public ReservationDTO addReservation1(@RequestBody Reservation Reservation) {
		return reservationService.addReservationDTO(Reservation);
	}

	@GetMapping("/")
	public String get(){
		return  "hello";
	}
}
