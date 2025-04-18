package tn.esprit.pi.sponsorms.controllers;

import lombok.RequiredArgsConstructor;
import org.keycloak.representations.idm.UserRepresentation;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import tn.starter.shared.common.utils.KeycloakAdminService;

@RestController
@RequiredArgsConstructor
@RequestMapping("/admin")
public class AdminController {

	private final KeycloakAdminService keycloakAdminService;

	@GetMapping("/users/{id}")
	public UserRepresentation getUserById(@PathVariable String id) {
		return keycloakAdminService.getUserById(id);
	}
}
