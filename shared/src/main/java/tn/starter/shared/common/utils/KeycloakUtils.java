package tn.starter.shared.common.utils;

import lombok.extern.slf4j.Slf4j;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.stereotype.Component;

import java.util.Collection;
import java.util.Collections;
import java.util.Map;

@Slf4j
@Component
public class KeycloakUtils {

    private Jwt getJwt() {
        try {
            Object principal = SecurityContextHolder.getContext().getAuthentication().getPrincipal();
            if (principal instanceof Jwt jwt) {
                return jwt;
            } else {
                log.warn("Principal is not an instance of Jwt: {}", principal.getClass().getName());
            }
        } catch (Exception e) {
            log.error("Error while extracting JWT from SecurityContext", e);
        }
        return null;
    }

    public String getCurrentUserId() {
        Jwt jwt = getJwt();
        return jwt != null ? jwt.getSubject() : null;
    }

    public String getCurrentUserEmail() {
        Jwt jwt = getJwt();
        return jwt != null ? jwt.getClaim("email") : null;
    }

    public String getCurrentUserName() {
        Jwt jwt = getJwt();
        return jwt != null ? jwt.getClaim("preferred_username") : null;
    }

    public String getCurrentUserFirstName() {
        Jwt jwt = getJwt();
        return jwt != null ? jwt.getClaim("given_name") : null;
    }

    public String getCurrentUserLastName() {
        Jwt jwt = getJwt();
        return jwt != null ? jwt.getClaim("family_name") : null;
    }
    public Collection<String> getCurrentUserRoles() {
        Jwt jwt = getJwt();
        if (jwt == null) {
            return Collections.emptyList();
        }

        try {
            Map<String, Object> realmAccess = jwt.getClaim("realm_access");
            if (realmAccess != null && realmAccess.containsKey("roles")) {
                return (Collection<String>) realmAccess.get("roles");
            }
        } catch (Exception e) {
            log.error("Failed to extract roles from JWT", e);
        }

        return Collections.emptyList();
    }
}