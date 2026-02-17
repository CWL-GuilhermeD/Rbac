package br.com.gdev.Rbac.dto.user;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public class UserUpdateAdminDTO {

	@NotBlank(message = "O campo Login deve ser preenchido.")
	@Size(min = 3, max = 255, message = "O tamanho do login deve ser entre 3 e 255 caracteres.")
	private String userName;

	@NotBlank(message = "O campo Email deve ser preenchido.")
	@Email(message = "Email no padrão incorreto.")
	private String email;

	@NotBlank(message = "O campo Senha deve ser preenchido.")
	@Size(min = 8, message = "Senha deve ter no minimo 8 caracteres.")
	private String password;

	@NotNull(message = "O campo enabled não pode ser null.")
	private boolean enabled;

	@NotNull(message = "O campo account non locked não pode ser null.")
	private boolean accountNonLocked;

	@NotNull(message = "O campo account non expired não pode ser null.")
	private boolean accountNonExpired;

	@NotNull(message = "O campo credential non expired não pode ser null.")
	private boolean credentialNonExpired;
	
	public UserUpdateAdminDTO() {
		
	}

	public UserUpdateAdminDTO(
			@NotBlank(message = "O campo Login deve ser preenchido.") @Size(min = 3, max = 255, message = "O tamanho do login deve ser entre 3 e 255 caracteres.") String userName,
			@NotBlank(message = "O campo Email deve ser preenchido.") @Email(message = "Email no padrão incorreto.") String email,
			@NotBlank(message = "O campo Senha deve ser preenchido.") @Size(min = 8, message = "Senha deve ter no minimo 8 caracteres.") String password,
			@NotNull(message = "O campo enabled não pode ser null.") boolean enabled,
			@NotNull(message = "O campo account non locked não pode ser null.") boolean accountNonLocked,
			@NotNull(message = "O campo account non expired não pode ser null.") boolean accountNonExpired,
			@NotNull(message = "O campo credential non expired não pode ser null.") boolean credentialNonExpired) {
		this.userName = userName;
		this.email = email;
		this.password = password;
		this.enabled = enabled;
		this.accountNonLocked = accountNonLocked;
		this.accountNonExpired = accountNonExpired;
		this.credentialNonExpired = credentialNonExpired;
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

	public boolean isEnabled() {
		return enabled;
	}

	public void setEnabled(boolean enabled) {
		this.enabled = enabled;
	}

	public boolean isAccountNonLocked() {
		return accountNonLocked;
	}

	public void setAccountNonLocked(boolean accountNonLocked) {
		this.accountNonLocked = accountNonLocked;
	}

	public boolean isAccountNonExpired() {
		return accountNonExpired;
	}

	public void setAccountNonExpired(boolean accountNonExpired) {
		this.accountNonExpired = accountNonExpired;
	}

	public boolean isCredentialNonExpired() {
		return credentialNonExpired;
	}

	public void setCredentialNonExpired(boolean credentialNonExpired) {
		this.credentialNonExpired = credentialNonExpired;
	}

}
