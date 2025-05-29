package tn.esprit.pi.sponsorms.controllers;

import lombok.RequiredArgsConstructor;
import org.keycloak.representations.idm.UserRepresentation;
import org.springframework.web.bind.annotation.*;
import tn.esprit.pi.sponsorms.services.KeycloakService;

import java.util.List;
import java.util.Map;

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
}
