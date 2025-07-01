package tn.esprit.pi.reservationhandler.service;

import feign.FeignException;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import tn.esprit.pi.reservationhandler.client.EventClient;
import tn.esprit.pi.reservationhandler.dto.*;
import tn.esprit.pi.reservationhandler.entities.Reservation;
import tn.esprit.pi.reservationhandler.entities.Reservation.ReservationStatus;
import tn.esprit.pi.reservationhandler.exception.ReservationException;
import tn.esprit.pi.reservationhandler.mapper.ReservationMapper;
import tn.esprit.pi.reservationhandler.repository.ReservationRepository;
import tn.starter.shared.common.dto.EventDTO;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
@Slf4j
@Transactional
public class ReservationServiceImpl implements ReservationService {

    private final ReservationRepository reservationRepository;
    private final KafkaProducerService kafkaProducerService;
    private final ReservationMapper reservationMapper;
    private final EventClient eventClient;

    @Override
    public ReservationResponse createReservation(ReservationCreateRequest request, String userId, String userEmail) {
        log.info("Creating reservation for user {} and event {}", userId, request.getEventId());

        // Create and save reservation with PENDING status (no validation)
        Reservation reservation = createReservationEntityWithoutValidation(request, userId, userEmail);
        Reservation savedReservation = reservationRepository.save(reservation);

        // Publish Kafka event for PENDING reservation
        publishReservationCreatedEvent(savedReservation);

        log.info("Successfully created pending reservation with ID: {}", savedReservation.getId());
        return reservationMapper.toResponse(savedReservation);
    }

    @Override
    public ReservationResponse confirmReservation(String reservationId, String userId) {
        log.info("Confirming reservation with ID: {} for user: {}", reservationId, userId);

        Reservation reservation = reservationRepository.findById(reservationId)
                .orElseThrow(() -> new ReservationException("Reservation not found with ID: " + reservationId));

        // Check if user owns this reservation
        if (!reservation.getUserId().equals(userId)) {
            throw new ReservationException("User not authorized to confirm this reservation");
        }

        if (reservation.getStatus() == ReservationStatus.CONFIRMED) {
            throw new ReservationException("Reservation is already confirmed");
        }

        if (reservation.getStatus() == ReservationStatus.CANCELLED) {
            throw new ReservationException("Cannot confirm a cancelled reservation");
        }

        // Update reservation status to CONFIRMED
        reservation.setStatus(ReservationStatus.CONFIRMED);
        Reservation savedReservation = reservationRepository.save(reservation);

        // Publish Kafka event for confirmation
        publishReservationConfirmedEvent(savedReservation);

        log.info("Successfully confirmed reservation with ID: {}", reservationId);
        return reservationMapper.toResponse(savedReservation);
    }

    @Override
    public void cancelReservation(String reservationId, String userId) {
        log.info("Cancelling reservation with ID: {} for user: {}", reservationId, userId);

        Reservation reservation = reservationRepository.findById(reservationId)
                .orElseThrow(() -> new ReservationException("Reservation not found with ID: " + reservationId));

        // Check if user owns this reservation
        if (!reservation.getUserId().equals(userId)) {
            throw new ReservationException("User not authorized to cancel this reservation");
        }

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

    private EventDTO validateEventExists(String eventId) {
        try {
            // Convert String eventId to Long for the EventClient
            Long eventIdLong = Long.parseLong(eventId);
            EventDTO event = eventClient.getEventById(eventIdLong);
            log.info("Event validated successfully: {}", event.id());
            return event;
        } catch (NumberFormatException e) {
            throw new ReservationException("Invalid event ID format: " + eventId);
        } catch (FeignException.NotFound e) {
            throw new ReservationException("Event not found with ID: " + eventId);
        } catch (FeignException e) {
            log.error("Error validating event with ID {}: {}", eventId, e.getMessage());
            throw new ReservationException("Failed to validate event: " + e.getMessage());
        }
    }

    private Reservation createReservationEntity(ReservationCreateRequest request, String userId, String userEmail, EventDTO event) {
        return Reservation.builder()
                .eventId(request.getEventId())
                .userId(userId)
                .seatCount(request.getSeatCount())
                .status(ReservationStatus.PENDING) // Start with PENDING status
                .userEmail(userEmail)
                .eventName(event.title() != null ? event.title() : "Event-" + request.getEventId())
                .eventDate(event.startDate() != null ? event.startDate().atStartOfDay() : LocalDateTime.now().plusDays(30))
                .totalPrice(calculateTotalPrice(request.getSeatCount(), event))
                .build();
    }

    private Reservation createReservationEntityWithoutValidation(ReservationCreateRequest request, String userId, String userEmail) {
        return Reservation.builder()
                .eventId(request.getEventId())
                .userId(userId)
                .seatCount(request.getSeatCount())
                .status(ReservationStatus.PENDING) // Start with PENDING status
                .userEmail(userEmail)
                .eventName("Event-" + request.getEventId()) // Default event name without validation
                .eventDate(LocalDateTime.now().plusDays(30)) // Default event date
                .totalPrice(calculateTotalPriceWithoutEvent(request.getSeatCount())) // Calculate price without event data
                .build();
    }

    private Double calculateTotalPrice(Integer seatCount, EventDTO event) {
        // Use default price since EventDTO doesn't have price field
        double pricePerSeat = 50.0; // Default price per seat
        return pricePerSeat * seatCount;
    }

    private Double calculateTotalPriceWithoutEvent(Integer seatCount) {
        // Default price per seat when no event validation is performed
        double pricePerSeat = 50.0; // Default price per seat
        return pricePerSeat * seatCount;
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

    private void publishReservationConfirmedEvent(Reservation reservation) {
        ReservationEvent event = ReservationEvent.builder()
                .type("RESERVATION_CONFIRMED")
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
