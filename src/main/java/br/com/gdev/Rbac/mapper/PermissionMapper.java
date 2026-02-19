package br.com.gdev.Rbac.mapper;

import br.com.gdev.Rbac.common.VerifyEntity;
import br.com.gdev.Rbac.common.VerifyRecord;
import br.com.gdev.Rbac.domain.PermissionModel;
import br.com.gdev.Rbac.dto.permission.PermissionCreateDTO;
import br.com.gdev.Rbac.dto.permission.PermissionResponseAllDTO;
import br.com.gdev.Rbac.dto.permission.PermissionResponseSimpleDTO;
import br.com.gdev.Rbac.dto.permission.PermissionUpdateDTO;

public class PermissionMapper {

	public static PermissionModel convertCreateDTOToEntity(PermissionCreateDTO dto) {

		VerifyRecord.requireNonNullRecord(dto, "O CreateDTO não pode ser null.");

		PermissionModel entity = new PermissionModel();

		entity.setName(dto.getName());
		entity.setDescription(dto.getDescription());

		return entity;
	}

	public static PermissionModel convertUpdateDTOToEntity(PermissionUpdateDTO dto, PermissionModel entity) {

		VerifyEntity.requireNonNullEntity(entity, "Entity Permission não pode ser null.");
		VerifyEntity.requireNonNullEntity(dto, "O Record Permission Update não pode ser null.");

		entity.setName(dto.getName());
		entity.setDescription(dto.getDescription());

		return entity;
	}

	public static PermissionResponseSimpleDTO convertEntityToResponseSimpleDTO(PermissionModel entity) {

		VerifyEntity.requireNonNullEntity(entity, "Entity Permission não pode ser null");

		return new PermissionResponseSimpleDTO(entity.getName(), entity.getDescription());

	}

	public static PermissionResponseAllDTO convertEntityToResponseAllDTO(PermissionModel entity) {

		VerifyEntity.requireNonNullEntity(entity, "Entity Permission não pode ser null");

		return new PermissionResponseAllDTO(entity.getId(), entity.getName(), entity.getDescription(),
				entity.getCreatedAt(), entity.getCreatedBy(), entity.getUpdatedAt(), entity.getUpdatedBy());
	}
}
