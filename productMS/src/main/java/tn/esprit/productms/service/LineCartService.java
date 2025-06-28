package tn.esprit.productms.service;

import tn.starter.shared.common.dto.LineCartDTO;
import tn.starter.shared.jpa.services.IGenericService;

public interface LineCartService extends IGenericService<LineCartDTO,Long> {
    // Declare the custom method in the service interface
    LineCartDTO createLineCart(LineCartDTO dto);
    public void ajoutProdutToCart(LineCartDTO dto,String userId);
    public long getLineCartAvailable(String userId);
}
