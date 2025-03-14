package tn.esprit.pi.forumms.controllers;

import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.pi.forumms.entities.Poste;
import tn.esprit.pi.forumms.servicesInterfaces.posteInterface;
import java.util.List;

@AllArgsConstructor
@RestController
@RequestMapping("/postes")
public class posteController {
    posteInterface posteService;
    @PostMapping
    public Poste publierPoste(@RequestBody Poste poste) {
        return posteService.publierPoste(poste);
    }

    @GetMapping
    public List<Poste> getAllPostes() {
        return posteService.getAllPostes();
    }
}
