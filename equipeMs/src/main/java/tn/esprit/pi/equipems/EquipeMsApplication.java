package tn.esprit.pi.equipems;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication(scanBasePackages = {"tn.esprit.pi", "tn.starter.shared"})
public class EquipeMsApplication {

    public static void main(String[] args) {
        SpringApplication.run(EquipeMsApplication.class, args);
    }

}
