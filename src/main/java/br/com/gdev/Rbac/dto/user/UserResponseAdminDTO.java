package br.com.gdev.Rbac.dto.user;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

public record UserResponseAdminDTO(
		UUID id, 
		String userName, 
		String Email, 
		boolean enabled, 
		boolean accountNonLocked,
		boolean accountNonExpired,
		boolean credentialNonExpired,
		LocalDateTime createdAt,
		String createdBy,
		LocalDateTime updateAt,
		String updateBy,
		List<String> roles,
		List<String> permissions
		
		) {

}
