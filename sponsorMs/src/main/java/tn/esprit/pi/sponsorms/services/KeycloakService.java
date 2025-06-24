package tn.esprit.pi.sponsorms.services;

import jakarta.annotation.PostConstruct;
import lombok.extern.slf4j.Slf4j;
import org.keycloak.OAuth2Constants;
import org.keycloak.admin.client.Keycloak;
import org.keycloak.admin.client.KeycloakBuilder;
import org.keycloak.admin.client.resource.UserResource;
import org.keycloak.representations.idm.GroupRepresentation;
import org.keycloak.representations.idm.RoleRepresentation;
import org.keycloak.representations.idm.UserRepresentation;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.*;
import java.util.stream.Collectors;

@Slf4j
@Service
public class KeycloakService {

	@Value("${keycloak.server.url}")
	private String serverUrl;

	@Value("${keycloak.realm}")
	private String realm;

	@Value("${keycloak.client.id}")
	private String clientId;

	@Value("${keycloak.admin.username}")
	private String adminUsername;

	@Value("${keycloak.admin.password}")
	private String adminPassword;


	private Keycloak keycloak;

	@PostConstruct
	public void init() {
		this.keycloak = KeycloakBuilder.builder()
				.serverUrl(serverUrl)
				.realm(realm)
				.clientId(clientId)
				.username(adminUsername)
				.password(adminPassword)
				.grantType(OAuth2Constants.PASSWORD)
				.build();
	}

	public int getTotalUsers() {
		return keycloak.realm(realm).users().count();
	}

	public Map<String, Integer> getUserCountByRole(List<String> roleNames) {
		Map<String, Integer> stats = new HashMap<>();
		List<UserRepresentation> allUsers = keycloak.realm(realm).users().list();

		for (String roleName : roleNames) {
			int count = 0;
			for (UserRepresentation user : allUsers) {
				List<GroupRepresentation> userGroups = keycloak.realm(realm)
						.users()
						.get(user.getId())
						.groups();

				for (GroupRepresentation group : userGroups) {
					List<RoleRepresentation> groupRoles = keycloak.realm(realm)
							.groups()
							.group(group.getId())
							.roles()
							.realmLevel()
							.listEffective(); // includes composite roles

					boolean hasRole = groupRoles.stream()
							.anyMatch(role -> role.getName().equals(roleName));

					if (hasRole) {
						count++;
						break;
					}
				}
			}
			stats.put(roleName, count);
		}
		return stats;
	}
	public List<String> getUserRoles(String userId) {
		UserResource userResource = keycloak.realm(realm).users().get(userId);
		List<RoleRepresentation> roles = userResource.roles().realmLevel().listEffective();
		return roles.stream().map(RoleRepresentation::getName).collect(Collectors.toList());
	}

	public List<UserRepresentation> getAllUsers() {
		return keycloak.realm(realm).users().list();
	}
	public Map<UserRepresentation, List<String>> getAllUsersWithRoles() {
		List<UserRepresentation> users = getAllUsers();
		Map<UserRepresentation, List<String>> result = new HashMap<>();

		for (UserRepresentation user : users) {
			List<String> roles = getUserRoles(user.getId());
			result.put(user, roles);
		}
		return result;
	}

	public long getTotalEnabledUsers() {
		return keycloak.realm(realm).users().list()
				.stream()
				.filter(UserRepresentation::isEnabled)
				.count();
	}

	public long getTotalConnectedUsers() {
		return keycloak.realm(realm).users().list()
				.stream()
				.filter(user -> {
					try {
						return !keycloak.realm(realm)
								.users()
								.get(user.getId())
								.getUserSessions()
								.isEmpty();
					} catch (Exception e) {
						return false;
					}
				})
				.count();
	}

	public List<UserRepresentation> getRecentlyCreatedUsers(int limit) {
		return keycloak.realm(realm).users().list()
				.stream()
				.sorted(Comparator.comparing(UserRepresentation::getCreatedTimestamp).reversed())
				.limit(limit)
				.collect(Collectors.toList());
	}

	public long getUsersLoggedInToday() {
		return keycloak.realm(realm).users().list()
				.stream()
				.filter(user -> {
					Map<String, List<String>> attrs = user.getAttributes();
					if (attrs != null && attrs.containsKey("lastLoginTime")) {
						String ts = attrs.get("lastLoginTime").get(0);
						return ts.startsWith(LocalDate.now().toString()); // YYYY-MM-DD
					}
					return false;
				})
				.count();
	}
}
