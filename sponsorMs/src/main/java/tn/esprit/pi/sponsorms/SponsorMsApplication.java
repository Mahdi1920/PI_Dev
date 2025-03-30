package tn.esprit.pi.sponsorms;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.jdbc.DataSourceAutoConfiguration;
import org.springframework.boot.autoconfigure.orm.jpa.HibernateJpaAutoConfiguration;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.data.mongodb.config.EnableMongoAuditing;

@SpringBootApplication
@ComponentScan(basePackages = {"tn.esprit.pi.sponsorms", "tn.starter.shared.common.utils"}) // Ensure that KeycloakUtils is in the scanned package
@EnableMongoAuditing
public class SponsorMsApplication {

	public static void main(String[] args) {
		SpringApplication.run(SponsorMsApplication.class, args);
	}

}
