package tn.esprit.pi.reservationreader.service;

import tn.esprit.pi.reservationreader.dto.ReservationResponse;

import java.util.List;

public interface ReservationService {

    ReservationResponse getReservationById(String id, String currentUserId);

    List<ReservationResponse> getAllReservations();

    List<ReservationResponse> getReservationsByUserId(String userId);

    List<ReservationResponse> getReservationsByEventId(String eventId);

    List<ReservationResponse> getReservationsByStatus(String status);

    List<ReservationResponse> getReservationsByUserIdAndEventId(String userId, String eventId);

    List<ReservationResponse> getReservationsByEventIdAndStatus(String eventId, String status);
}
