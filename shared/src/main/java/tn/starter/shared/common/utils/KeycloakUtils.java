package tn.starter.shared.common.utils;

public class KeycloakUtils {
}
/*

package tn.starter.shared.common.utils;

import lombok.extern.slf4j.Slf4j;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.stereotype.Component;

@Slf4j
@Component
public class KeycloakUtils {

	public String getCurrentUserId() {
		Jwt jwt = (Jwt) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		return jwt.getSubject(); // This is the Keycloak User ID (UUID)
	}

	public String getCurrentUserEmail() {
		Jwt jwt = (Jwt) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		return jwt.getClaim("email");
	}

	public String getCurrentUserName() {
		Jwt jwt = (Jwt) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		return jwt.getClaim("preferred_username");
	}

	public String getCurrentUserFirstName() {
		Jwt jwt = (Jwt) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		return jwt.getClaim("given_name");
	}
	public String getCurrentUserLastName() {
		Jwt jwt = (Jwt) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		return jwt.getClaim("family_name");
	}
}
 */