package tn.esprit.pi.reservationdatasync;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.kafka.annotation.EnableKafka;

@SpringBootApplication
@EnableKafka
public class ReservationDataSyncApplication {

	public static void main(String[] args) {
		SpringApplication.run(ReservationDataSyncApplication.class, args);
	}

}
