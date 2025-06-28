package tn.esprit.pi.equipems.services;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import tn.esprit.pi.equipems.entity.JoueurEntity;
import tn.starter.shared.common.dto.JoueurDTO;
import tn.starter.shared.mongo.services.IGenericServiceImpl;


@Service
@RequiredArgsConstructor
public class JoueurServiceImpl extends IGenericServiceImpl<JoueurDTO, JoueurEntity, String> implements JoueurService {



}


