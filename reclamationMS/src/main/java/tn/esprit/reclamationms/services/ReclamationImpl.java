package tn.esprit.reclamationms.services;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import tn.esprit.reclamationms.entities.Reclamation;
import tn.esprit.reclamationms.mappers.ReclamationMapper;
import tn.esprit.reclamationms.repositories.ReclamationRepository;
import tn.starter.shared.common.dto.ReclamationDTO;
import tn.starter.shared.mongo.services.IGenericService;
import tn.starter.shared.mongo.services.IGenericServiceImpl;

import java.util.List;

@Slf4j
@Service
@RequiredArgsConstructor
public class ReclamationImpl extends IGenericServiceImpl<ReclamationDTO, Reclamation,String> implements IReclamationInterface {
//    private final ReclamationRepository reclamationRepository;
//    private final ReclamationMapper reclamationMapper;

}
