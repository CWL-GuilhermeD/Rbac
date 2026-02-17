package br.com.gdev.Rbac.dto.permission;

import java.time.LocalDateTime;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record PermissionUpdateAllDTO(
		
		@NotBlank(message = "O campo nome não pode ser vazio.")
		@Size(min = 3, max = 255, message = "O tamanho do nome deve ser entre 3 e 255 caracteres.")
		String name,
		@Size(max = 255, message = "O tamanho maximo da descrição é de 255 caracteres.")
		String description,
		@NotBlank(message = "O campo created at, não pode ser vazio.")
		LocalDateTime createdAt,
		@NotBlank(message = "O campo created by, não pode ser vazio.")
		String createdBy,
		@NotBlank(message = "O campo updated at, não pode ser vazio.")
		LocalDateTime updatedAt,
		@NotBlank(message = "O campo updated by, não pode ser vazio.")
		String updatedBy
		) {

}
