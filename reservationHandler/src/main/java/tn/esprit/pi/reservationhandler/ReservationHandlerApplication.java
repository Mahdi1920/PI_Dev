package tn.esprit.pi.reservationhandler;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.FilterType;
import org.springframework.kafka.annotation.EnableKafka;
import tn.starter.shared.common.utils.EmailService;

@SpringBootApplication
@EnableKafka
@EnableFeignClients
@ComponentScan(
    basePackages = {"tn.esprit.pi.reservationhandler", "tn.starter.shared"},
    excludeFilters = @ComponentScan.Filter(
        type = FilterType.ASSIGNABLE_TYPE, 
        classes = {EmailService.class}
    )
)
public class ReservationHandlerApplication {

	public static void main(String[] args) {
		SpringApplication.run(ReservationHandlerApplication.class, args);
	}

}
