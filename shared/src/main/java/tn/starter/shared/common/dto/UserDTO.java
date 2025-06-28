package tn.starter.shared.common.dto;

import java.util.List;
import java.util.Map;

public record UserDTO(
		int totalUsers,
		long enabledUsers,
		long connectedUsers,
		long usersLoggedInToday,
		Map<String, Integer> userCountByRole,
		List<String>recentlyCreatedUsernames

) {
}
