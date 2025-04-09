package tn.esprit.pi.userms.controllers;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import tn.esprit.pi.userms.entities.User;
import tn.esprit.pi.userms.services.IUserService;
import tn.esprit.pi.shared.common.dto.UserDTO;
import tn.esprit.pi.shared.jpa.controllers.GenericController;

@RequiredArgsConstructor
@RestController
@RequestMapping("/api/user")
public class UserController extends GenericController<UserDTO, Long> {

	private final IUserService userService;

	@PostMapping("/entity")
	public User addUser(@RequestBody User user) {
		return userService.addUser(user);
	}

	@PostMapping("/entity1")
	public UserDTO addUser1(@RequestBody User user) {
		return userService.addUser1(user);
	}
}
