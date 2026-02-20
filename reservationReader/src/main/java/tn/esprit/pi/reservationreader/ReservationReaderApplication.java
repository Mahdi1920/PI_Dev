package tn.esprit.pi.reservationreader;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.jdbc.DataSourceAutoConfiguration;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.FilterType;
import tn.starter.shared.common.utils.EmailService;

@SpringBootApplication(exclude = {DataSourceAutoConfiguration.class})
@ComponentScan(
    basePackages = {"tn.esprit.pi.reservationreader", "tn.starter.shared"},
    excludeFilters = @ComponentScan.Filter(
        type = FilterType.ASSIGNABLE_TYPE, 
        classes = {EmailService.class}
    )
)
public class ReservationReaderApplication {

	public static void main(String[] args) {
		SpringApplication.run(ReservationReaderApplication.class, args);
	}

}
