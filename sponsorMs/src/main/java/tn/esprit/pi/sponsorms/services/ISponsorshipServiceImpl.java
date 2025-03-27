package tn.esprit.pi.sponsorms.services;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import tn.esprit.pi.sponsorms.entities.SponsorshipDeal;
import tn.starter.shared.common.dto.SponsorshipDealDTO;
import tn.starter.shared.mongo.services.IGenericService;
import tn.starter.shared.mongo.services.IGenericServiceImpl;

@Service
@RequiredArgsConstructor
public class ISponsorshipServiceImpl extends IGenericServiceImpl<SponsorshipDealDTO, SponsorshipDeal,String> implements IGenericService<SponsorshipDealDTO, String> {
}
