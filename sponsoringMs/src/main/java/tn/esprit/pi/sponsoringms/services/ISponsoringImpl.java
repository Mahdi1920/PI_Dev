package tn.esprit.pi.sponsoringms.services;

import org.springframework.stereotype.Service;
import tn.esprit.pi.sponsoringms.entities.Sponsoring;
import tn.starter.shared.common.dto.SponsoringDTO;
import tn.starter.shared.mongo.services.IGenericServiceImpl;

@Service
public class ISponsoringImpl extends IGenericServiceImpl<SponsoringDTO,Sponsoring,String> implements ISponsoringService {
}
