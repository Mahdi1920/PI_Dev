package tn.esprit.pi.reservationreader.service;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import tn.esprit.pi.reservationreader.document.ReservationDocument;
import tn.esprit.pi.reservationreader.dto.ReservationResponse;
import tn.esprit.pi.reservationreader.exception.ReservationNotFoundException;
import tn.esprit.pi.reservationreader.repository.ReservationRepository;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Slf4j
public class ReservationServiceImpl implements ReservationService {

    private final ReservationRepository reservationRepository;

    @Override
    public ReservationResponse getReservationById(String id, String currentUserId) {
        log.info("Getting reservation by ID: {} for user: {}", id, currentUserId);
        
        ReservationDocument document = reservationRepository.findById(id)
                .orElseThrow(() -> new ReservationNotFoundException("Reservation not found with ID: " + id));
        
        return mapToResponse(document);
    }

    @Override
    public List<ReservationResponse> getAllReservations() {
        log.info("Getting all reservations");
        
        List<ReservationDocument> documents = reservationRepository.findAll();
        return documents.stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    @Override
    public List<ReservationResponse> getReservationsByUserId(String userId) {
        log.info("Getting reservations for user: {}", userId);
        
        List<ReservationDocument> documents = reservationRepository.findByUserId(userId);
        return documents.stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    @Override
    public List<ReservationResponse> getReservationsByEventId(String eventId) {
        log.info("Getting reservations for event: {}", eventId);
        
        List<ReservationDocument> documents = reservationRepository.findByEventId(eventId);
        return documents.stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    @Override
    public List<ReservationResponse> getReservationsByStatus(String status) {
        log.info("Getting reservations with status: {}", status);
        
        List<ReservationDocument> documents = reservationRepository.findByStatus(status);
        return documents.stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    @Override
    public List<ReservationResponse> getReservationsByUserIdAndEventId(String userId, String eventId) {
        log.info("Getting reservations for user: {} and event: {}", userId, eventId);
        
        List<ReservationDocument> documents = reservationRepository.findByUserIdAndEventId(userId, eventId);
        return documents.stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    @Override
    public List<ReservationResponse> getReservationsByEventIdAndStatus(String eventId, String status) {
        log.info("Getting reservations for event: {} with status: {}", eventId, status);
        
        List<ReservationDocument> documents = reservationRepository.findByEventIdAndStatus(eventId, status);
        return documents.stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    private ReservationResponse mapToResponse(ReservationDocument document) {
        return ReservationResponse.builder()
                .reservationId(document.getReservationId())
                .eventId(document.getEventId())
                .userId(document.getUserId())
                .seatCount(document.getSeatCount())
                .status(document.getStatus())
                .createdAt(document.getCreatedAt())
                .updatedAt(document.getUpdatedAt())
                .userEmail(document.getUserEmail())
                .eventName(document.getEventName())
                .eventDate(document.getEventDate())
                .totalPrice(document.getTotalPrice())
                .build();
    }
}
