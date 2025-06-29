package tn.esprit.pi.reservationhandler.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import tn.starter.shared.common.dto.EventDTO;

@FeignClient(name = "eventMs", path = "/api/event")
public interface EventClient {
    
    @GetMapping("/getById/{id}")
    EventDTO getEventById(@PathVariable("id") Long id);
}
