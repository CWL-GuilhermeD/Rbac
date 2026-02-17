package br.com.gdev.Rbac.domain;

import java.util.HashSet;
import java.util.Set;
import java.util.UUID;

import jakarta.persistence.*;

import lombok.AccessLevel;
import lombok.Getter;
import lombok.Setter;

@Getter @Setter
@AttributeOverride(name = "createdAt", column = @Column(name = "created_at", updatable = false, nullable = false))
@AttributeOverride(name = "createdBy", column = @Column(name = "created_by", updatable = false, nullable = false))
@AttributeOverride(name = "updatedAt", column = @Column(name = "updated_at", nullable = false))
@AttributeOverride(name = "updatedBy", column = @Column(name = "updated_by", nullable = false))
@Entity
@Table(name = "users")

public class UserModel extends AuditableModel{
	
	@Id
    @Setter(AccessLevel.NONE)
    private UUID id;

    @Column(name = "user_name", nullable = false, unique = true)
    private String userName;

    @Column(name = "email", nullable = false, unique = true)
    private String email;

    @Column(name = "password", nullable = false)
    private String password;

    @Column(name = "enabled", nullable = false)
    private boolean enabled;

    @Column(name = "account_non_locked", nullable = false)
    private boolean accountNonLocked;

    @Column(name = "account_non_expired", nullable = false)
    private boolean accountNonExpired;

    @Column(name = "credential_non_expired", nullable = false)
    private boolean credentialNonExpired;

    @Setter(AccessLevel.NONE)
    @JoinTable(name = "users_roles",
            joinColumns = @JoinColumn(name = "user_id"),
            inverseJoinColumns = @JoinColumn(name = "role_id"))
    @ManyToMany(fetch = FetchType.LAZY)
    private Set<RoleModel> roles = new HashSet<>();
    
    public void addRole(RoleModel role) {
    	this.roles.add(role);
    	role.getUsers().add(this);
    }
    
    public void removeRole(RoleModel role) {
    	this.roles.remove(role);
    	role.getUsers().remove(this);
    }
    
    public UserModel() {
    	this.id = UUID.randomUUID();
    }
    
    public UserModel(String userName, String email, String password) {
    	this();
    	this.userName = userName;
    	this.email = email;
    	this.password = password;
    	this.enabled = true;
    	this.accountNonLocked = true;
    	this.accountNonExpired = true;
    	this.credentialNonExpired = true;
    }
}
