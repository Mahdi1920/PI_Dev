package tn.esprit.pi.infrastructus_ms.services;


import tn.esprit.pi.infrastructus_ms.entities.Infrastructure;
import tn.esprit.pi.infrastructus_ms.entities.Reservation;
import tn.esprit.pi.infrastructus_ms.exception.ResourceNotFoundException;
import tn.esprit.pi.infrastructus_ms.mappers.ReservationMapper;
import tn.esprit.pi.infrastructus_ms.repositories.InfrastructureRepository;
import tn.esprit.pi.infrastructus_ms.repositories.ReservationRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import tn.starter.shared.common.dto.ReservationDTO;
import tn.starter.shared.jpa.services.IGenericServiceImpl;

import java.time.LocalDate;
import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class IReservationServiceImpl extends IGenericServiceImpl<ReservationDTO,Reservation,Long> {
    
    private final ReservationRepository reservationRepository;
    private final InfrastructureRepository infrastructureRepository;
    private final ReservationMapper reservationMapper;



    public List<ReservationDTO> findByUserId(String userId) {
        return reservationMapper.toListDto(reservationRepository.findByUserId(userId));
    }
    
    public List<ReservationDTO> findByStatus(String status) {
        return reservationMapper.toListDto(reservationRepository.findByStatus(status));
    }
    
    public List<ReservationDTO> findByInfrastructureId(Long infrastructureId) {
        return reservationMapper.toListDto(reservationRepository.findByInfrastructureId(infrastructureId));
    }
    
    public List<ReservationDTO> findByUserIdAndStatus(String userId, String status) {
        return reservationMapper.toListDto(reservationRepository.findByUserIdAndStatus(userId, status));
    }
    
    public ReservationDTO save(ReservationDTO reservationDTO) {
        Reservation reservation = reservationMapper.toEntity(reservationDTO);
        if (reservation.getReservationDate() == null) {
            reservation.setReservationDate(LocalDate.now());
        }
        

        // Set infrastructure from ID
        Reservation finalReservation = reservation;
        Infrastructure infrastructure = infrastructureRepository.findById(reservation.getInfrastructure().getId())
                .orElseThrow(() -> new ResourceNotFoundException("Infrastructure", "id", finalReservation.getInfrastructure().getId()));
        reservation.setInfrastructure(infrastructure);
        
        reservation = reservationRepository.save(reservation);
        
        return reservationMapper.toDto(reservation);
    }
    
    public ReservationDTO update(Long id, ReservationDTO reservationDTO) {

        Reservation reservation = reservationRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Reservation", "id", id));
        
        reservationMapper.updateEntityFromDto(reservationDTO, reservation);
        
        // Set infrastructure from ID
        Reservation finalReservation = reservation;
        Infrastructure infrastructure = infrastructureRepository.findById(reservation.getInfrastructure().getId())
                .orElseThrow(() -> new ResourceNotFoundException("Infrastructure", "id", finalReservation.getInfrastructure().getId()));
        reservation.setInfrastructure(infrastructure);
        
        reservation = reservationRepository.save(reservation);
        
        return reservationMapper.toDto(reservation);
    }
    

    public Integer NbEeservationInfra(Long infraId) {
        return reservationRepository.findByInfrastructureId(infraId).size();
    } //method for report
}