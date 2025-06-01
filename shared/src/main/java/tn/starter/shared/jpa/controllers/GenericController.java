package tn.starter.shared.jpa.controllers;

import jakarta.validation.Valid;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import tn.starter.shared.jpa.services.IGenericService;
import java.util.List;
public class GenericController<DTO, ID> {

	@Autowired
	IGenericService<DTO, ID> genericService;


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

	@GetMapping("/getAll")
	public List<DTO> retrieveAll() {
		return genericService.retrieveAll();
	}

	@DeleteMapping("/delete/{id}")
	public void delete(@PathVariable("id") ID id) {
		genericService.delete(id);
	}
}
