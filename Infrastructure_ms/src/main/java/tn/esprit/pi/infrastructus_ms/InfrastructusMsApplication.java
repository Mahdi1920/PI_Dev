package tn.esprit.pi.infrastructus_ms;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;

@SpringBootApplication
@EnableJpaAuditing
public class InfrastructusMsApplication {

	public static void main(String[] args) {
		SpringApplication.run(InfrastructusMsApplication.class, args);
	}

}
