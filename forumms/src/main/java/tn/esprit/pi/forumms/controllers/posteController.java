package tn.esprit.pi.forumms.controllers;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.pi.forumms.entities.Poste;
import tn.esprit.pi.forumms.servicesInterfaces.posteInterface;
import tn.starter.shared.common.dto.PosteDTO;
import tn.starter.shared.jpa.controllers.GenericController;

import java.util.List;
import java.util.Optional;

@RequiredArgsConstructor
@RestController
@RequestMapping("/postes")
public class posteController extends GenericController<PosteDTO, Long>
{
    //  private final posteInterface posteService;
    /* public posteController(posteInterface posteService) {
        this.posteService = posteService;
    }
    @PostMapping
    public Poste publierPoste(@RequestBody Poste poste) {
        return posteService.publierPoste(poste);
    }

    @GetMapping
    public List<Poste> getAllPostes() {
        return posteService.getAllPostes();
    }


    @PutMapping("/{posteId}")
    public ResponseEntity<Poste> updatePoste(@PathVariable Long posteId, @RequestBody Poste updatedPoste) {
        Optional<Poste> updated = posteService.updatePoste(posteId, updatedPoste);
        return updated.map(ResponseEntity::ok).orElseGet(() -> ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{posteId}")
    public ResponseEntity<String> deletePoste(@PathVariable Long posteId) {
        return posteService.deletePoste(posteId) ?
                ResponseEntity.ok("Poste supprimé") :
                ResponseEntity.notFound().build();
    } */
}
