package tn.starter.shared.common.dto;

import java.util.Map;

public record DashboardAdminDTO(
		long totalDeals,
		Map<String, Long> dealsByStatus,
		Map<String, Long> dealsPerMonth,
		Map<String, Long> dealsPerSponsor,
		Map<String, Long> dealsPerEvent
) {
}
