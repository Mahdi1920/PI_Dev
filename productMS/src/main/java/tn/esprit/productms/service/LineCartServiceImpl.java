package tn.esprit.productms.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import tn.esprit.productms.entity.LineCart;
import tn.starter.shared.common.dto.LineCartDTO;
import tn.starter.shared.jpa.services.IGenericServiceImpl;
@Service
@RequiredArgsConstructor
public class LineCartServiceImpl extends IGenericServiceImpl<LineCartDTO, LineCart,Long> implements LineCartService {
}
