package br.com.gdev.Rbac.service;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import br.com.gdev.Rbac.domain.UserModel;
import br.com.gdev.Rbac.dto.user.UserCreateDTO;
import br.com.gdev.Rbac.dto.user.UserResponsePublicDTO;
import br.com.gdev.Rbac.mapper.UserMapper;
import br.com.gdev.Rbac.repository.UserRepository;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class UserService {
	
	private final UserRepository repository;
	private final PasswordEncoder passwordEncoder;
	
	public UserResponsePublicDTO registerUser(UserCreateDTO dto) {
		
		UserModel entity = UserMapper.convertCreateToEntity(dto);
		entity.setPassword(passwordEncoder.encode(dto.getPassword()));
		UserModel saveEntity = repository.save(entity);
		
		return UserMapper.convertEntityToResponsePublic(saveEntity);
	}
}
