package tn.starter.shared.common.utils;

import jakarta.annotation.PostConstruct;
import lombok.RequiredArgsConstructor;
import org.keycloak.OAuth2Constants;
import org.keycloak.admin.client.Keycloak;
import org.keycloak.admin.client.KeycloakBuilder;
import org.keycloak.representations.idm.UserRepresentation;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class KeycloakAdminService {

	private final KeycloakAdminProperties properties;
	private Keycloak keycloak;

	@PostConstruct
	public void init() {

	}

	public UserRepresentation getUserById(String userId) {
		return keycloak.realm(properties.getRealm())
				.users()
				.get(userId)
				.toRepresentation();
	}
}