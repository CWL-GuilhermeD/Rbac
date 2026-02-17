package br.com.gdev.Rbac.dto.user;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public class UserUpdatePublicDTO {
	
	@NotBlank(message = "O campo Login deve ser preenchido.")
	@Size(min = 3, max = 255, message = "O tamanho do login deve ser entre 3 e 255 caracteres.")
	private String userName;
	@NotBlank(message = "O campo Email deve ser preenchido.")
	@Email(message = "Email no padrão incorreto.")
	private String email;
	@NotBlank(message = "O campo Senha deve ser preenchido.")
	@Size(min = 8, message = "Senha deve ter no minimo 8 caracteres.")
	private String password;
	
	public UserUpdatePublicDTO() {
		
	}
	
	public UserUpdatePublicDTO(
			@NotBlank(message = "O campo Login deve ser preenchido.") @Size(min = 3, max = 255, message = "O tamanho do login deve ser entre 3 e 255 caracteres.") String userName,
			@NotBlank(message = "O campo Email deve ser preenchido.") @Email(message = "Email no padrão incorreto.") String email,
			@NotBlank(message = "O campo Senha deve ser preenchido.") @Size(min = 8, message = "Senha deve ter no minimo 8 caracteres.") String password) {
		super();
		this.userName = userName;
		this.email = email;
		this.password = password;
	}
	public String getUserName() {
		return userName;
	}
	public void setUserName(String userName) {
		this.userName = userName;
	}
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	public String getPassword() {
		return password;
	}
	public void setPassword(String password) {
		this.password = password;
	}
	
	
}
