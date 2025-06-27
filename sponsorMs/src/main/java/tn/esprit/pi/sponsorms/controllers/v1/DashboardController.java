package tn.esprit.pi.sponsorms.controllers.v1;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import tn.esprit.pi.sponsorms.services.DashboardService;
import tn.starter.shared.common.dto.DashboardAdminDTO;
import tn.starter.shared.common.dto.UserDTO;

@RestController
@RequestMapping("/api/dashboard/admin")
@RequiredArgsConstructor
public class DashboardController {

	private final DashboardService dashboardService;

	@GetMapping("/deals")
	public ResponseEntity<DashboardAdminDTO> getDashboard() {
		return ResponseEntity.ok(dashboardService.getAdminDashboard());
	}
	@GetMapping("/users")
	public ResponseEntity<UserDTO> getUserStats() {
		return ResponseEntity.ok(dashboardService.getUserStats());
	}
}