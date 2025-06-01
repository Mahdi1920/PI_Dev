package tn.esprit.pi.sponsorms.controllers.v1;

import lombok.RequiredArgsConstructor;
import org.keycloak.representations.idm.UserRepresentation;
import org.springframework.web.bind.annotation.*;
import tn.esprit.pi.sponsorms.services.KeycloakService;
import tn.starter.shared.common.dto.UserWithRolesDTO;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/admin/users")
@RequiredArgsConstructor
public class UserController {

	private final KeycloakService keycloakService;

	@GetMapping("/count")
	public int getTotalUsers() {
		return keycloakService.getTotalUsers();
	}

	@GetMapping("/by-role")
	public Map<String, Integer> getUserCountByRoles(@RequestParam List<String> roles) {
		return keycloakService.getUserCountByRole(roles);
	}

	@GetMapping("/all")
	public List<UserRepresentation> getAllUsers() {
		return keycloakService.getAllUsers();
	}

	@GetMapping("/users-with-roles")
	public List<UserWithRolesDTO> getAllUsersWithRoles() {
		Map<UserRepresentation, List<String>> users = keycloakService.getAllUsersWithRoles();

		return users.entrySet().stream()
				.map(entry -> new UserWithRolesDTO(
						entry.getKey().getId(),
						entry.getKey().getFirstName(),
						entry.getKey().getLastName(),
						entry.getKey().getUsername(),
						entry.getKey().getEmail(),
						entry.getKey().isEnabled(),
						entry.getValue()
				))
				.collect(Collectors.toList());
	}
}
