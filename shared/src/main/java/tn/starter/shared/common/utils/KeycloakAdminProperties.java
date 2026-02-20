package tn.starter.shared.common.utils;


import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Configuration;

@Data
@Configuration
@ConfigurationProperties(prefix = "keycloak.admin")
public class KeycloakAdminProperties {
	private String serverUrl;
	private String realm;
	private String username;
	private String password;
	private String clientId;
	private String clientSecret;
}
