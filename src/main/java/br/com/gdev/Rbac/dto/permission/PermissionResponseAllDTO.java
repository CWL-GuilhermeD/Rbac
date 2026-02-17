package br.com.gdev.Rbac.dto.permission;

import java.time.LocalDateTime;

public record PermissionResponseAllDTO(
		Long id, 
		String name, 
		String description, 
		LocalDateTime createdAt,
		String createdBy,
		LocalDateTime updatedAt,
		String updatedBy
		) {

}
