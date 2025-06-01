package tn.esprit.reclamationms.services;

import tn.starter.shared.common.dto.ReclamationDTO;
import tn.starter.shared.mongo.services.IGenericService;

public interface IReclamationInterface extends IGenericService<ReclamationDTO, String> {
    ReclamationDTO addWithEmail(ReclamationDTO dto); // 👈 Ajout ici
}
