package tn.esprit.pi.sponsoringms.controllers;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import tn.starter.shared.common.dto.SponsoringDTO;
import tn.starter.shared.mongo.controllers.GenericController;

@RequiredArgsConstructor
@RestController
@RequestMapping("/api/sponsoring/")
public class SponsoringController extends GenericController<SponsoringDTO,String> {
}
