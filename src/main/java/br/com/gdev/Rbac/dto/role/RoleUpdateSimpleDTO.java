package br.com.gdev.Rbac.dto.role;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record RoleUpdateSimpleDTO(
		
		@NotBlank(message = "O campo nome não pode ser vazio.")
		@Size(min = 3, max = 255, message = "O tamanho do nome deve ser entre 3 e 255 caracteres.")
		String name,
		@Size(max = 255, message = "O tamanho maximo da descrição é de 255 caracteres.")
		String description
		) {

}
