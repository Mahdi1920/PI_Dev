package tn.esprit.pi.forumms;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;

@EnableJpaAuditing
@SpringBootApplication
//@ComponentScan(basePackages = {"tn.esprit.pi.forumms", "tn.starter.shared.common"}) // Ensure that KeycloakUtils is in the scanned package

public class ForummsApplication {

    public static void main(String[] args) {
        SpringApplication.run(ForummsApplication.class, args);
    }

}
