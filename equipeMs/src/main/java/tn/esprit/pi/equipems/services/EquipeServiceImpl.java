package tn.esprit.pi.equipems.services;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;
import tn.esprit.pi.equipems.entity.EquipeEntity;
import tn.esprit.pi.equipems.repository.EquipeRepository;
import tn.starter.shared.common.dto.EquipeDTO;
import tn.starter.shared.common.utils.KeycloakUtils;
import tn.starter.shared.mongo.services.IGenericServiceImpl;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class EquipeServiceImpl extends IGenericServiceImpl<EquipeDTO, EquipeEntity, String> implements EquipeService {





}
