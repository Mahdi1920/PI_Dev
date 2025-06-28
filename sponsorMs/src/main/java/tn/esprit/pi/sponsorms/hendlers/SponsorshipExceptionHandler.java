package tn.esprit.pi.sponsorms.hendlers;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import tn.esprit.pi.sponsorms.exceptions.SponsorshipNotFoundException;

@RestControllerAdvice
public class SponsorshipExceptionHandler {

	@ExceptionHandler(SponsorshipNotFoundException.class)
	public ResponseEntity<String> handleSponsorshipNotFound(SponsorshipNotFoundException ex) {
		return ResponseEntity.status(HttpStatus.NOT_FOUND).body(ex.getMessage());
	}
}
