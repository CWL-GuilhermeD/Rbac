package br.com.gdev.Rbac.dto.role;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public class RoleCreateDTO {
	
	@NotBlank(message = "O campo nome não pode ser vazio.")
	@Size(min = 3, max = 255, message = "Tamanho de nome inválido.")
	private String name;
	
	@Size(max = 255, message = "O tamanho maximo é de 255 caracteres.")
	private String description;
}
