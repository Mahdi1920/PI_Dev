package tn.starter.shared.common.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AbstractAuthenticationToken;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.security.oauth2.server.resource.authentication.JwtAuthenticationToken;
import org.springframework.security.oauth2.server.resource.authentication.JwtGrantedAuthoritiesConverter;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.core.convert.converter.Converter;
import java.util.*;
import java.util.stream.Collectors;
import java.util.stream.Stream;

@Configuration
@EnableWebSecurity
@EnableMethodSecurity(prePostEnabled = true)
public class SecurityConfig {

	@Value("${spring.security.oauth2.resourceserver.jwt.jwk-set-uri}")
	String jwkSetUri;
	@Bean
	public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
		http.
				sessionManagement(sm-> sm.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
				.csrf(csrf -> csrf.disable())
				   .authorizeHttpRequests((authorize) -> authorize.requestMatchers(AUTH_WHITELIST).permitAll())
//               product autorization
                .authorizeHttpRequests((authorize) -> authorize.requestMatchers("/api/product/getAll").hasAnyRole("ADMIN","PARTICIPANT"))
                .authorizeHttpRequests((authorize) -> authorize.requestMatchers("/api/product/add").hasRole("ADMIN"))
                .authorizeHttpRequests((authorize) -> authorize.requestMatchers("/api/product/put").hasAnyRole("ADMIN","PARTICIPANT"))
                .authorizeHttpRequests((authorize) -> authorize.requestMatchers("/api/product/delete").hasRole("ADMIN"))
                .authorizeHttpRequests((authorize) -> authorize.requestMatchers("/api/product/getById/").hasAnyRole("ADMIN","PARTICIPANT"))
//               cart autorization
                .authorizeHttpRequests((authorize) -> authorize.requestMatchers("/api/cart/getAll").hasAnyRole("ADMIN","PARTICIPANT"))
                .authorizeHttpRequests((authorize) -> authorize.requestMatchers("/api/cart/add").hasRole("ADMIN"))
                .authorizeHttpRequests((authorize) -> authorize.requestMatchers("/api/cart/put").hasAnyRole("ADMIN","PARTICIPANT"))
                .authorizeHttpRequests((authorize) -> authorize.requestMatchers("/api/cart/*/confirm-commande").hasAnyRole("ADMIN","PARTICIPANT"))
                .authorizeHttpRequests((authorize) -> authorize.requestMatchers("/api/cart/delete").hasRole("ADMIN"))
                .authorizeHttpRequests((authorize) -> authorize.requestMatchers("/api/cart/*/confirm-facture").hasRole("ADMIN"))

                .authorizeHttpRequests((authorize) -> authorize.requestMatchers("/api/cart/getById/").hasAnyRole("ADMIN","PARTICIPANT"))
//               linecart autorization
                .authorizeHttpRequests((authorize) -> authorize.requestMatchers("/api/linecart/getAll").hasAnyRole("ADMIN","PARTICIPANT"))
                .authorizeHttpRequests((authorize) -> authorize.requestMatchers("/api/linecart/createlinecart/").hasAnyRole("ADMIN","PARTICIPANT"))
                .authorizeHttpRequests((authorize) -> authorize.requestMatchers("/api/linecart/put").hasAnyRole("ADMIN","PARTICIPANT"))
                .authorizeHttpRequests((authorize) -> authorize.requestMatchers("/api/linecart/delete").hasRole("ADMIN"))
                .authorizeHttpRequests((authorize) -> authorize.requestMatchers("/api/linecart/getById/").hasAnyRole("ADMIN","PARTICIPANT"))
                .authorizeHttpRequests((authorize) -> authorize.requestMatchers("/api/linecart/getcartavailble/").hasAnyRole("ADMIN","PARTICIPANT"))
                // reclamation autorization
                .authorizeHttpRequests((authorize) -> authorize.requestMatchers("/api/reclamation").hasAnyRole("ADMIN","PARTICIPANT"))
                // Sponsor ship autorization
				        .authorizeHttpRequests((authorize) -> authorize.requestMatchers("/api/v1/sponsorshipdeal/event/**").hasAnyRole("ADMIN","ORGANISATEUR","SPONSEUR"))
				        .authorizeHttpRequests((authorize) -> authorize.requestMatchers("/api/v1/sponsorshipdeal/deal/**").hasAnyRole("ADMIN","ORGANISATEUR"))
				        .authorizeHttpRequests((authorize) -> authorize.requestMatchers("/api/v1/sponsorshipdeal/getById/**").hasAnyRole("ADMIN","SPONSEUR","ORGANISATEUR"))
				        .authorizeHttpRequests((authorize) -> authorize.requestMatchers("/api/v1/sponsorshipdeal/**").hasAnyRole("ADMIN","SPONSEUR"))
				        .authorizeHttpRequests((authorize) -> authorize.requestMatchers("/api/v1/notifications/**").hasAnyRole("ADMIN","SPONSEUR","ORGANISATEUR","PARTICIPANT","PROPRIETAIRE"))
				        .authorizeHttpRequests((authorize) -> authorize.requestMatchers("/api/dashboard/admin/**").hasAnyRole("ADMIN","admin"))


				.authorizeHttpRequests((authorize) -> authorize.requestMatchers("/api/equipe/completes").hasAnyRole("ORGANISATEUR","JOUEURS" ))
				.authorizeHttpRequests((authorize) -> authorize.requestMatchers("/api/equipe/filterEquipe").hasAnyRole("ORGANISATEUR","JOUEURS" ))
				.authorizeHttpRequests((authorize) -> authorize.requestMatchers("/api/equipe/getAll").hasAnyRole("ORGANISATEUR","JOUEURS" ))
				.authorizeHttpRequests((authorize) -> authorize.requestMatchers("/api/equipe/getById/**").hasAnyRole("ORGANISATEUR","JOUEURS" ))

				.authorizeHttpRequests((authorize) -> authorize.requestMatchers( "/api/equipe/**").hasRole("JOUEURS" ))
				.authorizeHttpRequests((authorize) -> authorize.requestMatchers("/api/invitation/**").hasRole("JOUEURS"))
				.authorizeHttpRequests((authorize) -> authorize.requestMatchers("/api/event/**").hasRole("ORGANISATEUR"))
				.authorizeHttpRequests((authorize) -> authorize.requestMatchers("/api/tournoi/**").hasAnyRole("ORGANISATEUR"))
				.authorizeHttpRequests((authorize) -> authorize.requestMatchers("/api/match/**").hasRole("ORGANISATEUR"))
				.authorizeHttpRequests((authorize) -> authorize.requestMatchers("/api/abonnements/**").hasAnyRole("ADMIN","PROPRIETAIRE"))
				.authorizeHttpRequests((authorize) -> authorize.requestMatchers("/api/infrastructure/**").hasAnyRole("ADMIN","PROPRIETAIRE"))



				.authorizeHttpRequests((authorize) -> authorize.anyRequest().authenticated())
				.oauth2ResourceServer(oAuth2ResourceServerConfigurer -> oAuth2ResourceServerConfigurer.jwt(jwt-> jwt.jwtAuthenticationConverter(new JwtAuthConverter())) );

		return http.build();
	}

	private static final String[] AUTH_WHITELIST = {
			// -- Swagger UI v3
			"/v3/api-docs/**",
			"/v2/api-docs", "/swagger-resources", "/swagger-resources/**",
			"/swagger-ui/**",
			"/ws/**",
			"/api/deal/**",

	};

	public class JwtAuthConverter implements Converter<Jwt, AbstractAuthenticationToken> {
		private final JwtGrantedAuthoritiesConverter jwtGrantedAuthoritiesConverter = new JwtGrantedAuthoritiesConverter();

		@Override
		public AbstractAuthenticationToken convert(Jwt jwt) {
			Collection<GrantedAuthority> authorities = Stream.concat(
					jwtGrantedAuthoritiesConverter.convert(jwt).stream(),
					extractResourceRoles(jwt).stream()
			).collect(Collectors.toSet());
			return new JwtAuthenticationToken(jwt, authorities, jwt.getClaim("preferred_username"));
		}

		private Collection<GrantedAuthority> extractResourceRoles(Jwt jwt) {
			Map<String, Object> realmAccess;
			Collection<String> roles;
			if (jwt.getClaim("realm_access") == null) {
				return Set.of();
			}
			realmAccess = jwt.getClaim("realm_access");
			roles = (Collection<String>) realmAccess.get("roles");
			return roles.stream().map(role -> new SimpleGrantedAuthority("ROLE_" + role)).collect(Collectors.toSet());
		}
	}
}
