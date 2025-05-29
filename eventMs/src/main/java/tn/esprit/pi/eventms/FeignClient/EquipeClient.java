package tn.esprit.pi.eventms.FeignClient;

import org.springframework.cloud.openfeign.EnableFeignClients;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;
import tn.starter.shared.common.dto.EquipeDTO;
import org.springframework.cloud.openfeign.FeignClient;

import java.util.List;

@FeignClient(name="equipeMs")
public interface EquipeClient {

    @GetMapping("/api/equipe/getById/{id}")
    EquipeDTO getEquipeById(@PathVariable("id") String id);

    @GetMapping("/api/equipe/getAll")
    List<EquipeDTO> getAllEquipes();

    @GetMapping("/api/equipe/filterEquipe")
    List<EquipeDTO> getEquipesByFilters(
            @RequestParam(name = "type", required = false) String type,
            @RequestParam(name = "status", required = false) String status
    );

    @GetMapping("/api/equipe/completes")
    List<EquipeDTO> getEquipesCompletesByType(@RequestParam("type") String type);
}
