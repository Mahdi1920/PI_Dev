package tn.starter.shared.mongo.services;

import java.util.List;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface IGenericService<DTO,ID> {
	DTO add(DTO dto);
	DTO update(DTO dto);
	DTO retrieveById(ID id);
	List<DTO> retrieveAll();
	Page<DTO> retrieveAllPagination(Pageable pageable);
	void delete(ID id);

}
