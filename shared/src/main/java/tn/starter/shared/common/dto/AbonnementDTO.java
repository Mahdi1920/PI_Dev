package tn.starter.shared.common.dto;

import tn.starter.shared.common.enumes.AbonnementType;

import java.time.LocalDate;

public record AbonnementDTO(long id, String userId, LocalDate startDate, LocalDate endDate, AbonnementType type) {

}
