package br.com.gdev.Rbac.dto.permission;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public class PermissionUpdateDTO {
		
		@NotBlank(message = "O campo nome não pode ser vazio.")
		@Size(min = 3, max = 255, message = "O tamanho do nome deve ser entre 3 e 255 caracteres.")
		String name;
		@Size(max = 255, message = "O tamanho maximo da descrição é de 255 caracteres.")
		String description;
		
		public PermissionUpdateDTO() {
			
		}
		
		public PermissionUpdateDTO(
				@NotBlank(message = "O campo nome não pode ser vazio.") @Size(min = 3, max = 255, message = "O tamanho do nome deve ser entre 3 e 255 caracteres.") String name,
				@Size(max = 255, message = "O tamanho maximo da descrição é de 255 caracteres.") String description) {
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
