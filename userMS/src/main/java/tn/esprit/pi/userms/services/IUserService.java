package tn.esprit.pi.userms.services;

import tn.esprit.pi.userms.entities.User;
import tn.esprit.pi.shared.common.dto.UserDTO;
import tn.esprit.pi.shared.jpa.services.IGenericService;

public interface IUserService extends IGenericService<UserDTO, Long> {
	User addUser(User user);
	UserDTO addUser1(User user);
}
