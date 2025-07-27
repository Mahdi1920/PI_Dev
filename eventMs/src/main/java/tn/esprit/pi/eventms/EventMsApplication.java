package tn.esprit.pi.eventms;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.FilterType;
import tn.starter.shared.common.utils.EmailService;

@SpringBootApplication(scanBasePackages = {"tn.esprit.pi", "tn.starter.shared"})
@EnableFeignClients
@ComponentScan(
        basePackages = {"tn.esprit.pi.eventms", "tn.starter.shared"},
        excludeFilters = @ComponentScan.Filter(
                type = FilterType.ASSIGNABLE_TYPE,
                classes = {EmailService.class}
        )
)
public class EventMsApplication {

    public static void main(String[] args) {
        SpringApplication.run(EventMsApplication.class, args);
    }

}
