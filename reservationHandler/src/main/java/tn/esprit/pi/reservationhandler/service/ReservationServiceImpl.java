package tn.esprit.pi.reservationhandler.service;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import tn.esprit.pi.reservationhandler.dto.*;
import tn.esprit.pi.reservationhandler.entities.Reservation;
import tn.esprit.pi.reservationhandler.entities.Reservation.ReservationStatus;
import tn.esprit.pi.reservationhandler.exception.ReservationException;
import tn.esprit.pi.reservationhandler.mapper.ReservationMapper;
import tn.esprit.pi.reservationhandler.repository.ReservationRepository;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
@Slf4j
@Transactional
public class ReservationServiceImpl implements ReservationService {

    private final ReservationRepository reservationRepository;
    private final KafkaProducerService kafkaProducerService;
    private final ReservationMapper reservationMapper;

    @Override
    public ReservationResponse createReservation(ReservationCreateRequest request) {
        log.info("Creating reservation for user {} and event {}", request.getUserId(), request.getEventId());

        // Step 1: Create and save reservation
        Reservation reservation = createReservationEntity(request);
        Reservation savedReservation = reservationRepository.save(reservation);

        // Step 6: Publish Kafka event
        publishReservationCreatedEvent(savedReservation);

        log.info("Successfully created reservation with ID: {}", savedReservation.getId());
        return reservationMapper.toResponse(savedReservation);
    }

    @Override
    public void cancelReservation(String reservationId) {
        log.info("Cancelling reservation with ID: {}", reservationId);

        Reservation reservation = reservationRepository.findById(reservationId)
                .orElseThrow(() -> new ReservationException("Reservation not found with ID: " + reservationId));

        if (reservation.getStatus() == ReservationStatus.CANCELLED) {
            throw new ReservationException("Reservation is already cancelled");
        }

        // Update reservation status
        reservation.setStatus(ReservationStatus.CANCELLED);
        Reservation savedReservation = reservationRepository.save(reservation);

        // Publish Kafka event
        publishReservationCancelledEvent(savedReservation);

        log.info("Successfully cancelled reservation with ID: {}", reservationId);
    }


    private Reservation createReservationEntity(ReservationCreateRequest request) {
        return Reservation.builder()
                .eventId(request.getEventId())
                .userId(request.getUserId())
                .seatCount(request.getSeatCount())
                .status(ReservationStatus.CONFIRMED)
                .userEmail(request.getUserEmail())
                .eventName("Event-" + request.getEventId()) // Default event name
                .eventDate(LocalDateTime.now().plusDays(30)) // Default event date (30 days from now)
                .totalPrice(50.0 * request.getSeatCount()) // Default price per seat
                .build();
    }

    private void publishReservationCreatedEvent(Reservation reservation) {
        ReservationEvent event = ReservationEvent.builder()
                .type("RESERVATION_CREATED")
                .reservationId(reservation.getId())
                .eventId(reservation.getEventId())
                .userId(reservation.getUserId())
                .seatCount(reservation.getSeatCount())
                .status(reservation.getStatus().name())
                .timestamp(LocalDateTime.now())
                .userEmail(reservation.getUserEmail())
                .eventName(reservation.getEventName())
                .eventDate(reservation.getEventDate())
                .totalPrice(reservation.getTotalPrice())
                .build();

        kafkaProducerService.publishReservationEvent(event);
    }

    private void publishReservationCancelledEvent(Reservation reservation) {
        ReservationEvent event = ReservationEvent.builder()
                .type("RESERVATION_CANCELLED")
                .reservationId(reservation.getId())
                .eventId(reservation.getEventId())
                .userId(reservation.getUserId())
                .seatCount(reservation.getSeatCount())
                .status(reservation.getStatus().name())
                .timestamp(LocalDateTime.now())
                .userEmail(reservation.getUserEmail())
                .eventName(reservation.getEventName())
                .eventDate(reservation.getEventDate())
                .totalPrice(reservation.getTotalPrice())
                .build();

        kafkaProducerService.publishReservationEvent(event);
    }
}
