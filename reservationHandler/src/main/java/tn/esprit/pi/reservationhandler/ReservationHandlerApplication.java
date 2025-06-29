package tn.esprit.pi.reservationhandler;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.kafka.annotation.EnableKafka;

@SpringBootApplication
@EnableKafka
public class ReservationHandlerApplication {

	public static void main(String[] args) {
		SpringApplication.run(ReservationHandlerApplication.class, args);
	}

}
