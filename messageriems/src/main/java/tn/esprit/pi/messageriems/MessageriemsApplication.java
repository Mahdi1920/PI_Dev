package tn.esprit.pi.messageriems;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;
import org.springframework.data.mongodb.config.EnableMongoAuditing;

@SpringBootApplication
//@ComponentScan(basePackages = {"tn.esprit.pi.messageriems", "tn.starter.shared.common"}) // Ensure that KeycloakUtils is in the scanned package
@EnableJpaAuditing
public class MessageriemsApplication {

    public static void main(String[] args) {
        SpringApplication.run(MessageriemsApplication.class, args);
    }

}
