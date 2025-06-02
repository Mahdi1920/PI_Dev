package tn.starter.shared.common.dto;

import java.time.LocalDate;

public record ReservedDatesDTO(
    LocalDate startDate,
    LocalDate endDate
) {}
