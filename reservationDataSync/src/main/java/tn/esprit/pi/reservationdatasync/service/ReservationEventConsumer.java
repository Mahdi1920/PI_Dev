package tn.esprit.pi.reservationdatasync.service;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.kafka.support.KafkaHeaders;
import org.springframework.messaging.handler.annotation.Header;
import org.springframework.messaging.handler.annotation.Payload;
import org.springframework.stereotype.Service;
import tn.esprit.pi.reservationdatasync.document.ReservationDocument;
import tn.esprit.pi.reservationdatasync.dto.ReservationEvent;
import tn.esprit.pi.reservationdatasync.repository.ReservationRepository;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
@Slf4j
public class ReservationEventConsumer {

    private final ReservationRepository reservationRepository;

    @KafkaListener(topics = "${app.kafka.reservation-events-topic:reservations.events}", 
                   groupId = "${app.kafka.consumer-group:reservation-datasync-group}"
                    )
    public void consumeReservationEvent(
            @Payload ReservationEvent event,
            @Header(KafkaHeaders.RECEIVED_TOPIC) String topic,
            @Header(KafkaHeaders.RECEIVED_PARTITION) int partition,
            @Header(KafkaHeaders.OFFSET) long offset) {
        log.info("Received reservation event: {} from topic: {}, partition: {}, offset: {}",
                event, topic, partition, offset);

        try {
            processReservationEvent(event);
            log.info("Successfully processed reservation event: {}", event.getReservationId());
        } catch (Exception e) {
            log.error("Error processing reservation event: {}", e.getMessage(), e);
            // In a production environment, you might want to send this to a dead letter queue
            throw e;
        }
    }

    private void processReservationEvent(ReservationEvent event) {
        switch (event.getType()) {
            case "RESERVATION_CREATED":
                handleReservationCreated(event);
                break;
            case "RESERVATION_CONFIRMED":
                handleReservationConfirmed(event);
                break;
            case "RESERVATION_CANCELLED":
                handleReservationCancelled(event);
                break;
            default:
                log.warn("Unknown event type: {}", event.getType());
        }
    }

    private void handleReservationCreated(ReservationEvent event) {
        log.info("Processing RESERVATION_CREATED event for reservation: {}", event.getReservationId());

        // Check if reservation already exists (idempotency)
        if (reservationRepository.existsByReservationId(event.getReservationId())) {
            log.warn("Reservation already exists in MongoDB: {}", event.getReservationId());
            return;
        }

        // Create and save new reservation document
        ReservationDocument document = ReservationDocument.builder()
                .reservationId(event.getReservationId())
                .eventId(event.getEventId())
                .userId(event.getUserId())
                .seatCount(event.getSeatCount())
                .status(event.getStatus())
                .createdAt(event.getTimestamp())
                .updatedAt(LocalDateTime.now())
                .userEmail(event.getUserEmail())
                .eventName(event.getEventName())
                .eventDate(event.getEventDate())
                .totalPrice(event.getTotalPrice())
                .build();

        reservationRepository.save(document);
        log.info("Saved new reservation to MongoDB: {}", event.getReservationId());
    }

    private void handleReservationConfirmed(ReservationEvent event) {
        log.info("Processing RESERVATION_CONFIRMED event for reservation: {}", event.getReservationId());

        // Find existing reservation and update status
        reservationRepository.findByReservationId(event.getReservationId())
                .ifPresentOrElse(
                        document -> {
                            document.setStatus(event.getStatus());
                            document.setUpdatedAt(LocalDateTime.now());
                            reservationRepository.save(document);
                            log.info("Updated reservation status to CONFIRMED: {}", event.getReservationId());
                        },
                        () -> {
                            log.warn("Reservation not found for confirmation: {}", event.getReservationId());
                            // Create the document anyway to maintain consistency
                            ReservationDocument document = ReservationDocument.builder()
                                    .reservationId(event.getReservationId())
                                    .eventId(event.getEventId())
                                    .userId(event.getUserId())
                                    .seatCount(event.getSeatCount())
                                    .status(event.getStatus())
                                    .createdAt(event.getTimestamp())
                                    .updatedAt(LocalDateTime.now())
                                    .userEmail(event.getUserEmail())
                                    .eventName(event.getEventName())
                                    .eventDate(event.getEventDate())
                                    .totalPrice(event.getTotalPrice())
                                    .build();
                            reservationRepository.save(document);
                            log.info("Created confirmed reservation in MongoDB: {}", event.getReservationId());
                        }
                );
    }

    private void handleReservationCancelled(ReservationEvent event) {
        log.info("Processing RESERVATION_CANCELLED event for reservation: {}", event.getReservationId());

        // Find existing reservation and update status
        reservationRepository.findByReservationId(event.getReservationId())
                .ifPresentOrElse(
                        document -> {
                            document.setStatus(event.getStatus());
                            document.setUpdatedAt(LocalDateTime.now());
                            reservationRepository.save(document);
                            log.info("Updated reservation status to CANCELLED: {}", event.getReservationId());
                        },
                        () -> {
                            log.warn("Reservation not found for cancellation: {}", event.getReservationId());
                            // Create the document anyway to maintain consistency
                            ReservationDocument document = ReservationDocument.builder()
                                    .reservationId(event.getReservationId())
                                    .eventId(event.getEventId())
                                    .userId(event.getUserId())
                                    .seatCount(event.getSeatCount())
                                    .status(event.getStatus())
                                    .createdAt(event.getTimestamp())
                                    .updatedAt(LocalDateTime.now())
                                    .userEmail(event.getUserEmail())
                                    .eventName(event.getEventName())
                                    .eventDate(event.getEventDate())
                                    .totalPrice(event.getTotalPrice())
                                    .build();
                            reservationRepository.save(document);
                            log.info("Created cancelled reservation in MongoDB: {}", event.getReservationId());
                        }
                );
    }
}
