package br.com.gdev.Rbac.dto.role;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public class RoleCreateDTO {
	
	@NotBlank(message = "O campo nome não pode ser vazio.")
	@Size(min = 3, max = 255, message = "Tamanho de nome inválido.")
	private String name;
	
	@Size(max = 255, message = "O tamanho maximo é de 255 caracteres.")
	private String description;
	
	public RoleCreateDTO() {
		
	}

	public RoleCreateDTO(
			@NotBlank(message = "O campo nome não pode ser vazio.") @Size(min = 3, max = 255, message = "Tamanho de nome inválido.") String name,
			@Size(max = 255, message = "O tamanho maximo é de 255 caracteres.") String description) {
		super();
		this.name = name;
		this.description = description;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}
	
}
