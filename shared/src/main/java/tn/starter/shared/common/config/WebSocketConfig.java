package tn.starter.shared.common.config;

public class WebSocketConfig {
}


/*

package tn.starter.shared.common.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.messaging.simp.config.MessageBrokerRegistry;
import org.springframework.web.socket.config.annotation.EnableWebSocketMessageBroker;
import org.springframework.web.socket.config.annotation.StompEndpointRegistry;
import org.springframework.web.socket.config.annotation.WebSocketMessageBrokerConfigurer;

@Configuration
@EnableWebSocketMessageBroker
public class WebSocketConfig implements WebSocketMessageBrokerConfigurer {

	@Override
	public void registerStompEndpoints(StompEndpointRegistry registry) {
		registry.addEndpoint("/ws")
				.setAllowedOriginPatterns("http://localhost:4200") // Fix WebSocket CORS issue
				.withSockJS(); // Allow SockJS support
	}

	@Override
	public void configureMessageBroker(MessageBrokerRegistry registry) {
		registry.enableSimpleBroker("/user"); // Client subscribes to /topic/notifications
		registry.setApplicationDestinationPrefixes("/app"); // Messages sent to /app/ will be processed
		registry.setUserDestinationPrefix("/user");
	}
}
 */