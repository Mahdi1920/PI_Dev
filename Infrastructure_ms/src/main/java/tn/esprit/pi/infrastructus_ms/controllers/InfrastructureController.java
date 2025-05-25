package tn.esprit.pi.infrastructus_ms.controllers;


import tn.esprit.pi.infrastructus_ms.services.IInfrastructureService;
import tn.starter.shared.common.dto.InfrastructureDTO;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import tn.starter.shared.jpa.controllers.GenericController;

import java.util.List;

@RestController
@RequestMapping("/api/infrastructures")
@RequiredArgsConstructor
public class InfrastructureController extends GenericController<InfrastructureDTO,Long> {
    
    private final IInfrastructureService infrastructureService;
    

    

    
    @GetMapping("/disponible/{disponible}")
    public ResponseEntity<List<InfrastructureDTO>> getInfrastructuresByAvailability(@PathVariable Boolean disponible) {
        return ResponseEntity.ok(infrastructureService.findByAvailability(disponible));
    }
    
    @GetMapping("/type/{type}")
    public ResponseEntity<List<InfrastructureDTO>> getInfrastructuresByType(@PathVariable String type) {
        return ResponseEntity.ok(infrastructureService.findByType(type));
    }
    
    @GetMapping("/search/name")
    public ResponseEntity<List<InfrastructureDTO>> searchInfrastructuresByName(@RequestParam String keyword) {
        return ResponseEntity.ok(infrastructureService.searchByName(keyword));
    }
    
    @GetMapping("/search/location")
    public ResponseEntity<List<InfrastructureDTO>> searchInfrastructuresByLocation(@RequestParam String location) {
        return ResponseEntity.ok(infrastructureService.searchByLocation(location));
    }
    

}