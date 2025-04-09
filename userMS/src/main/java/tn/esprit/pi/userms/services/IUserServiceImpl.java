package tn.esprit.pi.userms.services;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import tn.esprit.pi.userms.entities.User;
import tn.esprit.pi.userms.mappers.UserMappers;
import tn.esprit.pi.userms.repositories.UserRepository;
import tn.esprit.pi.shared.common.dto.UserDTO;
import tn.esprit.pi.shared.jpa.services.IGenericServiceImpl;
@Service
@RequiredArgsConstructor
public class IUserServiceImpl extends IGenericServiceImpl<UserDTO,User,Long> implements IUserService {
	private final UserRepository repository;
	private final UserMappers mapper;
	@Override
	public User addUser(User user) {
		return repository.save(user);
	}

	@Override
	public UserDTO addUser1(User user) {
		return mapper.toDto(repository.save(user));
	}
}
