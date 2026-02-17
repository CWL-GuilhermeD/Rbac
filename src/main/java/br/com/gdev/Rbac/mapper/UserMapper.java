package br.com.gdev.Rbac.mapper;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

import br.com.gdev.Rbac.common.VerifyEntity;
import br.com.gdev.Rbac.common.VerifyRecord;
import br.com.gdev.Rbac.domain.PermissionModel;
import br.com.gdev.Rbac.domain.RoleModel;
import br.com.gdev.Rbac.domain.UserModel;
import br.com.gdev.Rbac.dto.user.UserCreateDTO;
import br.com.gdev.Rbac.dto.user.UserResponseAdminDTO;
import br.com.gdev.Rbac.dto.user.UserResponsePublicDTO;
import br.com.gdev.Rbac.dto.user.UserUpdateAdminDTO;
import br.com.gdev.Rbac.dto.user.UserUpdatePublicDTO;

public class UserMapper {

	public static UserModel convertCreateToEntity(UserCreateDTO dto) {

		VerifyRecord.requireNonNullRecord(dto, "O Record UserCreateDTO não pode ser null.");

		UserModel user = new UserModel();
		user.setUserName(dto.getUserName());
		user.setPassword(dto.getPassword());
		user.setEmail(dto.getEmail());

		return user;
	}

	public static UserModel convertUpdatePublicToEntity(UserUpdatePublicDTO dto, UserModel entity) {
		VerifyEntity.requireNonNullEntity(dto, "O Record UserUpdateAdminDTO não pode ser null.");
		VerifyEntity.requireNonNullEntity(entity, "Entity User não pode ser null.");
		
		entity.setUserName(dto.getUserName());
		entity.setEmail(dto.getEmail());
		entity.setPassword(dto.getPassword());
		
		return entity;
	}
	
	public static UserModel convertUpdateAdminToEntity(UserUpdateAdminDTO dto, UserModel entity) {
		VerifyEntity.requireNonNullEntity(dto, "Entity UserUpdateAdminDTO não pode ser null.");
		VerifyEntity.requireNonNullEntity(entity, "Entity User não pode ser null.");
		
		entity.setUserName(dto.getUserName());
		entity.setEmail(dto.getEmail());
		entity.setPassword(dto.getPassword());
		entity.setAccountNonLocked(dto.isAccountNonLocked());
		entity.setAccountNonExpired(dto.isAccountNonExpired());
		entity.setCredentialNonExpired(dto.isCredentialNonExpired());
		
		return entity;
	}

	public static UserResponseAdminDTO convertEntityToResponseAdmin(UserModel entity) {

		VerifyEntity.requireNonNullEntity(entity, "Entity User não pode ser null.");

		List<String> rolesNames = new ArrayList<String>();
		List<String> permissionsNames = new ArrayList<String>();

		if (entity != null && entity.getRoles() != null && !entity.getRoles().isEmpty()) {
			rolesNames = entity.getRoles().stream().map(RoleModel::getName).collect(Collectors.toList());
			permissionsNames = entity.getRoles().stream().flatMap(r -> r.getPermissions().stream())
					.map(PermissionModel::getName).collect(Collectors.toList());
		}

		return new UserResponseAdminDTO(entity.getId(), entity.getUserName(), entity.getEmail(), entity.isEnabled(),
				entity.isAccountNonLocked(), entity.isAccountNonExpired(), entity.isCredentialNonExpired(),
				entity.getCreatedAt(), entity.getCreatedBy(), entity.getUpdatedAt(), entity.getUpdatedBy(), rolesNames,
				permissionsNames);
	}

	public static UserResponsePublicDTO convertEntityToResponsePublic(UserModel entity) {

		VerifyEntity.requireNonNullEntity(entity, "Entity User não pode ser null.");
		return new UserResponsePublicDTO(entity.getId(), entity.getUserName(), entity.getEmail(),
				entity.getCreatedAt());
	}

}
