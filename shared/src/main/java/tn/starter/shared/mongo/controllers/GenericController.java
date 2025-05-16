package tn.starter.shared.mongo.controllers;

import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import tn.starter.shared.mongo.services.IGenericService;

@Slf4j
public class GenericController<DTO,ID> {
	@Autowired
	IGenericService<DTO,ID> genericService;

	@PostMapping("/add")
	public DTO add(@Valid @RequestBody DTO dto) {
		return genericService.add(dto);
	}
	@PutMapping("/put")
	public DTO update(@Valid @RequestBody DTO dto) {
		return genericService.update(dto);
	}
	@GetMapping("/getById/{id}")
	public DTO retrieveById(@PathVariable("id") ID id) {
		return genericService.retrieveById(id);
	}
//	@GetMapping("/getAll")
//	public List<DTO> retrieveAll() {
//		return genericService.retrieveAll();
//	}
	@GetMapping("/getAll")
	public ResponseEntity<Page<DTO>> retrieveAll( @RequestParam(name = "page", defaultValue = "0") int page,
												  @RequestParam(name = "size", defaultValue = "10") int size) {
		Pageable pageable = PageRequest.of(page, size);
		Page<DTO> result = genericService.retrieveAll(pageable);
		return ResponseEntity.ok(result);
	}

	@DeleteMapping("/delete/{id}")
	public void delete(@PathVariable("id") ID id) {
		genericService.delete(id);
	}

}
