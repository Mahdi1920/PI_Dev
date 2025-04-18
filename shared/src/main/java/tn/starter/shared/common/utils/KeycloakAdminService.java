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
		keycloak = KeycloakBuilder.builder()
				.serverUrl(properties.getServerUrl())
				.realm(properties.getRealm())
				.clientId(properties.getClientId())
				.clientSecret(properties.getClientSecret())
				.grantType(OAuth2Constants.CLIENT_CREDENTIALS)
				.build();
	}

	public UserRepresentation getUserById(String userId) {
		return keycloak.realm(properties.getRealm())
				.users()
				.get(userId)
				.toRepresentation();
	}
}