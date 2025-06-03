package tn.esprit.pi.infrastructus_ms.services;


import lombok.extern.slf4j.Slf4j;
import tn.esprit.pi.infrastructus_ms.entities.Infrastructure;
import tn.esprit.pi.infrastructus_ms.entities.Reservation;
import tn.esprit.pi.infrastructus_ms.exception.ResourceNotFoundException;
import tn.esprit.pi.infrastructus_ms.mappers.ReservationMapper;
import tn.esprit.pi.infrastructus_ms.repositories.AbonnementRepository;
import tn.esprit.pi.infrastructus_ms.repositories.InfrastructureRepository;
import tn.esprit.pi.infrastructus_ms.repositories.ReservationRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import tn.starter.shared.common.dto.DashboardStatsDTO;
import tn.starter.shared.common.dto.InfrastructureStatsDTO;
import tn.starter.shared.common.dto.MonthlyStatsDTO;
import tn.starter.shared.common.dto.ReservationDTO;
import tn.starter.shared.common.dto.ReservedDatesDTO;
import tn.starter.shared.jpa.services.IGenericServiceImpl;

import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Transactional
@Slf4j
public class IReservationServiceImpl extends IGenericServiceImpl<ReservationDTO,Reservation,Long> {
    
    private final ReservationRepository reservationRepository;
    private final InfrastructureRepository infrastructureRepository;
    private final ReservationMapper reservationMapper;
    private final MailService emailService;
    private final AbonnementRepository abonnementRepository;



    public List<ReservationDTO> findByStatus(String status) {
        return reservationMapper.toListDto(reservationRepository.findByStatus(status));
    }
    
    public List<ReservationDTO> findByInfrastructureId(Long infrastructureId) {
        return reservationMapper.toListDto(reservationRepository.findByInfrastructureId(infrastructureId));
    }
    


    public List<ReservationDTO> findByEmail(String email) {
        return reservationMapper.toListDto(reservationRepository.findByEmail(email));
    }
    
    public List<ReservationDTO> findByEmailAndStatus(String email, String status) {
        return reservationMapper.toListDto(reservationRepository.findByEmailAndStatus(email, status));
    }

    public ReservationDTO save(ReservationDTO reservationDTO) {
        // Get infrastructure ID directly from DTO (not from mapped entity)
        Long infrastructureId = reservationDTO.infrastructure().id();

        // Fetch full infrastructure entity
        Infrastructure infrastructure = infrastructureRepository.findById(infrastructureId)
                .orElseThrow(() -> new IllegalArgumentException("Infrastructure not found with id: " + infrastructureId));

        // Convert DTO to entity
        Reservation reservation = reservationMapper.toEntity(reservationDTO);

        // Manually set the full infrastructure
        reservation.setInfrastructure(infrastructure);

        // Set reservation date if null
        if (reservation.getReservationDate() == null) {
            reservation.setReservationDate(LocalDate.now());
        }

        // Save and return
        Reservation savedReservation = reservationRepository.save(reservation);
        return reservationMapper.toDto(savedReservation);
    }

    public ReservationDTO update(ReservationDTO reservationDTO) {
        // Validate that the reservation exists
        Long reservationId = reservationDTO.id();
        if (reservationId == null) {
            throw new IllegalArgumentException("Reservation ID cannot be null for update operation");
        }

        // Find existing reservation
        Reservation existingReservation = reservationRepository.findById(reservationId)
                .orElseThrow(() -> new ResourceNotFoundException("Reservation not found with id: " + reservationId));

        // Update infrastructure if changed
        if (existingReservation.getInfrastructure().getId() != reservationDTO.infrastructure().id()) {
            Infrastructure newInfrastructure = infrastructureRepository.findById(reservationDTO.infrastructure().id())
                    .orElseThrow(() -> new ResourceNotFoundException("Infrastructure not found with id: " + reservationDTO.infrastructure().id()));
            existingReservation.setInfrastructure(newInfrastructure);
        }

        // Update fields
        existingReservation.setStartDate(reservationDTO.startDate());
        existingReservation.setEndDate(reservationDTO.endDate());
        existingReservation.setEmail(reservationDTO.email());
        existingReservation.setStatus(reservationDTO.status());

        // Save and return
        return reservationMapper.toDto(reservationRepository.save(existingReservation));
    }
    

    public Integer NbEeservationInfra(Long infraId) {
        return reservationRepository.findByInfrastructureId(infraId).size();
    } //method for report

    public List<ReservedDatesDTO> getReservedDates(Long infrastructureId) {
        return reservationRepository.findReservedDatesByInfrastructureId(infrastructureId);
    }
    
    public ReservationDTO approveReservation(Long id) {
        Reservation reservation = reservationRepository.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("Reservation not found with id: " + id));
            
        reservation.setStatus(Reservation.STATUS_APPROVED);
        Reservation savedReservation = reservationRepository.save(reservation);
        
        // Send approval email
        emailService.sendReservationApprovalEmail(
            reservation.getEmail(),
            reservation.getInfrastructure().getNom(),
            reservation.getStartDate().toString(),
            reservation.getEndDate().toString()
        );
        
        return reservationMapper.toDto(savedReservation);
    }

    public List<InfrastructureStatsDTO> getTopInfrastructuresStats() {
        return reservationRepository.findTopInfrastructuresWithPercentage()
                .stream()
                .limit(5)
                .collect(Collectors.toList());
    }

    public List<MonthlyStatsDTO> getMonthlyStats() {
        return reservationRepository.findMonthlyReservationStats();
    }
    
    public DashboardStatsDTO getDashboardStats() {
        long totalReservations = reservationRepository.count();
        long totalInfrastructures = infrastructureRepository.count();
        long totalAbonnements = abonnementRepository.count();
        long activeAbonnements = abonnementRepository.countByEndDateAfter(LocalDate.now());
        long pendingReservations = reservationRepository.countByStatus(Reservation.STATUS_PENDING);
        
        return new DashboardStatsDTO(
            totalReservations,
            totalInfrastructures,
            totalAbonnements,
            activeAbonnements,
            pendingReservations
        );
    }
}