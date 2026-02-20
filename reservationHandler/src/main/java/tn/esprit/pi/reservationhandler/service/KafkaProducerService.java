package tn.esprit.pi.reservationhandler.service;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.kafka.support.SendResult;
import org.springframework.stereotype.Service;
import tn.esprit.pi.reservationhandler.dto.ReservationEvent;

import java.util.concurrent.CompletableFuture;

@Service
@RequiredArgsConstructor
@Slf4j
public class KafkaProducerService {

    private final KafkaTemplate<String, ReservationEvent> kafkaTemplate;

    @Value("${app.kafka.reservation-events-topic:reservations.events}")
    private String reservationEventsTopic;

    public void publishReservationEvent(ReservationEvent event) {
        try {
            log.info("Publishing reservation event: {}", event);
            
            CompletableFuture<SendResult<String, ReservationEvent>> future = 
                kafkaTemplate.send(reservationEventsTopic, event.getReservationId(), event);
                
            future.whenComplete((result, exception) -> {
                if (exception == null) {
                    log.info("Successfully published event [{}] with offset=[{}]", 
                        event.getReservationId(), result.getRecordMetadata().offset());
                } else {
                    log.error("Failed to publish event [{}] due to: {}", 
                        event.getReservationId(), exception.getMessage());
                }
            });
        } catch (Exception e) {
            log.error("Error publishing reservation event: {}", e.getMessage(), e);
            throw new RuntimeException("Failed to publish reservation event", e);
        }
    }
}
