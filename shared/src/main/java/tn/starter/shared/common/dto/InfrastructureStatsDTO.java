package tn.starter.shared.common.dto;

public record InfrastructureStatsDTO(
    String infrastructureName,
    Long reservationCount,
    Double percentage
) {}
