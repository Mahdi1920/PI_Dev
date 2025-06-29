package tn.esprit.pi.reservationhandler.service;

import tn.esprit.pi.reservationhandler.dto.ReservationCreateRequest;
import tn.esprit.pi.reservationhandler.dto.ReservationResponse;

public interface ReservationService {
    
    ReservationResponse createReservation(ReservationCreateRequest request, String userId, String userEmail);
    
    ReservationResponse confirmReservation(String reservationId, String userId);
    
    void cancelReservation(String reservationId, String userId);
}
