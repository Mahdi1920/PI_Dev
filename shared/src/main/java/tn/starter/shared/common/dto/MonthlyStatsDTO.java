package tn.starter.shared.common.dto;

public record MonthlyStatsDTO(
    String infrastructureName,
    String month,
    Long reservationCount
) {
    public MonthlyStatsDTO {
        if (infrastructureName == null || month == null || reservationCount == null) {
            throw new IllegalArgumentException("All fields must be provided");
        }
    }
}
