package br.com.gdev.Rbac.mapper;

import br.com.gdev.Rbac.common.VerifyEntity;
import br.com.gdev.Rbac.common.VerifyRecord;
import br.com.gdev.Rbac.domain.RoleModel;
import br.com.gdev.Rbac.dto.role.RoleCreateDTO;
import br.com.gdev.Rbac.dto.role.RoleResponseAllDTO;
import br.com.gdev.Rbac.dto.role.RoleResponseSimpleDTO;
import br.com.gdev.Rbac.dto.role.RoleUpdateDTO;

public class RoleMapper {

	public static RoleModel convertCreateDTOToEntity(RoleCreateDTO dto) {
		VerifyRecord.requireNonNullRecord(dto, "O RoleCreatedDTO não pode ser null.");

		RoleModel role = new RoleModel();
		role.setName(dto.getName());
		role.setDescription(dto.getDescription());

		return role;

	}

	public static RoleModel convertUpdateDTOToEntity(RoleUpdateDTO dto, RoleModel entity) {
		VerifyEntity.requireNonNullEntity(entity, "Entity Role não pode ser null.");
		VerifyEntity.requireNonNullEntity(dto, "O RoleUpdate não pode ser null.");

		entity.setName(dto.getName());
		entity.setDescription(dto.getDescription());

		return entity;

	}

	public static RoleResponseSimpleDTO convertEntityToResponseSimple(RoleModel entity) {
		VerifyEntity.requireNonNullEntity(entity, "Entity Role não pode ser null.");

		return new RoleResponseSimpleDTO(entity.getName(), entity.getDescription());
	}

	public static RoleResponseAllDTO convertEntityToResponseAll(RoleModel entity) {
		VerifyEntity.requireNonNullEntity(entity, "Entity Role não pode ser null.");

		return new RoleResponseAllDTO(entity.getId(), entity.getName(), entity.getDescription(), entity.getCreatedAt(),
				entity.getCreatedBy(), entity.getUpdatedAt(), entity.getUpdatedBy());
	}
}
