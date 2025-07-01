package tn.esprit.pi.messageriems;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;

@SpringBootApplication
@EnableJpaAuditing
public class MessageriemsApplication {

    public static void main(String[] args) {
        SpringApplication.run(MessageriemsApplication.class, args);
    }

}
