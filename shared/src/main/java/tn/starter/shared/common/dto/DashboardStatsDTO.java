package tn.starter.shared.common.dto;

public record DashboardStatsDTO(
    long totalReservations,
    long totalInfrastructures,
    long totalAbonnements,
    long activeAbonnements,
    long pendingReservations
) {}
