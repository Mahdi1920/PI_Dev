package tn.esprit.pi.sponsorms.services;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;
import tn.esprit.pi.sponsorms.repositories.SponsorshipDealRepository;
import tn.starter.shared.common.dto.DashboardAdminDTO;
import tn.starter.shared.common.dto.UserDTO;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Slf4j
@Service
@RequiredArgsConstructor
public class DashboardService {
	private final SponsorshipDealRepository dealRepository;
	private final SimpMessagingTemplate messagingTemplate;
	private final KeycloakService keycloakService;

	public DashboardAdminDTO getAdminDashboard() {
		long total = dealRepository.count();

		Map<String, Long> dealsByStatus = dealRepository.countDealsByStatus()
				.stream()
				.collect(Collectors.toMap(StatusCountProjection::get_id, StatusCountProjection::getCount));

		Map<String, Long> dealsPerMonth = dealRepository.countDealsByMonth()
				.stream()
				.collect(Collectors.toMap(MonthCountProjection::get_id, MonthCountProjection::getCount,
						(a, b) -> a, LinkedHashMap::new));

		log.info("dealsPerSponsor :" + dealRepository.countDealsBySponsor());
		Map<String, Long> dealsPerSponsor = dealRepository.countDealsBySponsor()
				.stream()
				.filter(e -> e.get_id() != null)
				.collect(Collectors.toMap(GroupedCountProjection::get_id, GroupedCountProjection::getCount));

		Map<String, Long> dealsPerEvent = dealRepository.countDealsByEvent()
				.stream()
				.collect(Collectors.toMap(GroupedEventCountProjection::getTitle, GroupedEventCountProjection::getCount));
		log.info("dealsPerEvent :" + dealsPerEvent);
		return new DashboardAdminDTO(total, dealsByStatus, dealsPerMonth,dealsPerSponsor,dealsPerEvent);
	}

	public UserDTO getUserStats() {
		List<String> roles = List.of("ADMIN", "USER", "ORGANISATEUR", "SPONSEUR", "PARTICIPANT", "PROPRIETAIRE");

		int totalUsers = keycloakService.getTotalUsers();
		long enabledUsers = keycloakService.getTotalEnabledUsers();
		long connectedUsers = keycloakService.getTotalConnectedUsers();
		long usersLoggedInToday = keycloakService.getUsersLoggedInToday();
		log.info("users Logged In Today:" + usersLoggedInToday);
		Map<String, Integer> usersByRole = keycloakService.getUserCountByRole(roles);

		List<String> recentUsernames = keycloakService.getRecentlyCreatedUsers(5).stream()
				.map(u -> u.getUsername())
				.toList();

		return new UserDTO(
				totalUsers,
				enabledUsers,
				connectedUsers,
				usersLoggedInToday,
				usersByRole,
				recentUsernames
		);
	}

	public void notifyAdminDashboardUpdate() {
		DashboardAdminDTO dto = getAdminDashboard();
		messagingTemplate.convertAndSend("/topic/deals", dto);
	}
	@Scheduled(cron = "0 */5 * * * *" )
	public void notifyAdminDashboardUsersUpdate() {
		UserDTO dto = getUserStats();
		messagingTemplate.convertAndSend("/topic/users", dto);
	}
}
