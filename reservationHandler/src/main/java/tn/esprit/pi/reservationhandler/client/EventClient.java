package tn.esprit.pi.reservationhandler.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import tn.esprit.pi.reservationhandler.dto.EventDto;

@FeignClient(name = "eventMs", url = "${app.event-service.url:http://localhost:8085}")
public interface EventClient {

    @GetMapping("/api/events/{id}")
    EventDto getEventById(@PathVariable("id") String id);
}
