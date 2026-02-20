package tn.esprit.reservationms.services;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import tn.esprit.reservationms.entities.Reservation;
import tn.esprit.reservationms.mappers.ReservationMapper;
import tn.esprit.reservationms.repositories.ReservationRepository;
import tn.starter.shared.common.dto.ReservationDTO;
import tn.starter.shared.common.dto.UserDTO;
import tn.starter.shared.jpa.services.IGenericServiceImpl;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ReservationServiceImpl extends  IGenericServiceImpl<ReservationDTO, Reservation,Long> implements IReservationService {
	private final ReservationRepository repository;
	@Override
	public Reservation addReservation(Reservation reservation) {
		return repository.save(reservation);
	}

	@Override
	public ReservationDTO addReservationDTO(Reservation reservation) {
		return new ReservationDTO();
	}

	@Override
	public ReservationDTO addReservation1(Reservation reservation) {
		return null;
	}

}
