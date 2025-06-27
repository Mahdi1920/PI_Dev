package tn.esprit.pi.messageriems.ChatConfig;

import org.springframework.http.server.ServerHttpRequest;
import org.springframework.web.socket.WebSocketHandler;
import org.springframework.web.socket.server.support.DefaultHandshakeHandler;
import java.security.Principal;
import java.util.Map;
import java.util.UUID;

public class CustomHandshakeHandler extends DefaultHandshakeHandler {
    @Override
    protected Principal determineUser(
            ServerHttpRequest request,
            WebSocketHandler wsHandler,
            Map<String, Object> attributes
    ) {
        // You can extract username from request params or headers if needed
        // For now, generate a random unique name (or assign based on session)
        return new Principal() {
            @Override
            public String getName() {
                return UUID.randomUUID().toString(); // TEMP: replace with actual username
            }
        };
    }
}
