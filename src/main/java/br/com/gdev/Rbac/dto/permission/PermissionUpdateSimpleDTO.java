package br.com.gdev.Rbac.dto.permission;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record PermissionUpdateSimpleDTO(
		@NotBlank(message = "O campo name deve ser preenchido.")
		@Size(min = 3, max = 255, message = "O campo name deve estar entre 3 a 255 caracteres.")
		String name, 
		@Size(max = 255, message = "O tamanho maximo da descrição é de 255 caracteres.")
		String description) {

}
