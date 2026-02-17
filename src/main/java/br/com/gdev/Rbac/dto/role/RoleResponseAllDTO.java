package br.com.gdev.Rbac.dto.role;

import java.time.LocalDateTime;

public record RoleResponseAllDTO(
		
		Long id,
		String name,
		String description,
		LocalDateTime createdAt,
		String createdBy,
		LocalDateTime updatedAt,
		String updatedBy
		
		) {

}
