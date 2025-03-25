package tn.esprit.pi.sponsoringms.services;

import lombok.RequiredArgsConstructor;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;
import tn.esprit.pi.sponsoringms.entities.Sponsoring;
import tn.esprit.pi.sponsoringms.repositories.SponsoringRepositories;
import tn.starter.shared.common.dto.SponsoringDTO;
import tn.starter.shared.mongo.services.IGenericServiceImpl;

@Service
@RequiredArgsConstructor
public class ISponsoringImpl extends IGenericServiceImpl<SponsoringDTO,Sponsoring,String> implements ISponsoringService {
}
