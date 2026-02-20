package tn.esprit.reservationms.services;


import tn.esprit.reservationms.entities.Reservation;
import tn.starter.shared.common.dto.ReservationDTO;
import tn.starter.shared.common.dto.UserDTO;
import tn.starter.shared.jpa.services.IGenericService;

public interface IReservationService extends IGenericService<ReservationDTO, Long> {
	Reservation addReservation(Reservation user);
	ReservationDTO addReservationDTO(Reservation reservation);
	ReservationDTO addReservation1(Reservation reservation);

}
