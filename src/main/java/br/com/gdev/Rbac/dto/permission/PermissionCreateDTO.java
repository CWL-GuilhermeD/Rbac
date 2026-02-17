package br.com.gdev.Rbac.dto.permission;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public class PermissionCreateDTO {
	
	@NotBlank(message = "O campo name precisa ser preenchido.")
	@Size(min = 3, max = 255, message = "O campo nome pode ter entre 3 a 255 caracteres.")
	private String name;
	
	@Size(max = 255, message = "O campo description pode ter no máximo 255 caracteres.")
	private String description;
}
