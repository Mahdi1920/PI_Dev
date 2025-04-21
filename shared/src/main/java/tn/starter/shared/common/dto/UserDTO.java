package tn.starter.shared.common.dto;

public record UserDTO(
		long id,
		String firstName,
		String lastName,
		String email,
		String username,
		String phoneNumber,
		String address,
		String role) {
}
