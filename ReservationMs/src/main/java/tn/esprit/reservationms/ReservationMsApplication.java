package tn.esprit.reservationms;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;

@SpringBootApplication
@EnableJpaAuditing
@ComponentScan(basePackages = "tn.starter.*")
@ComponentScan(basePackages = "tn.esprit.*")
@ComponentScan(basePackages = "tn.starter.shared.common.mappers")
public class ReservationMsApplication {

    public static void main(String[] args) {
        SpringApplication.run(ReservationMsApplication.class, args);
    }

}
