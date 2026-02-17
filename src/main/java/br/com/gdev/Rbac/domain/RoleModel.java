package br.com.gdev.Rbac.domain;

import java.util.HashSet;
import java.util.Set;

import jakarta.persistence.*;

import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@AllArgsConstructor
@NoArgsConstructor
@Setter @Getter
@AttributeOverride(name = "createdAt", column = @Column(name = "created_at", updatable = false, nullable = false))
@AttributeOverride(name = "createdBy", column = @Column(name = "created_by", updatable = false, nullable = false))
@AttributeOverride(name = "updatedAt", column = @Column(name = "updated_at", nullable = false))
@AttributeOverride(name = "updatedBy", column = @Column(name = "updated_by", nullable = false))
@Entity
@Table(name = "roles")

public class RoleModel extends AuditableModel{
	
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Setter(AccessLevel.NONE)
    private Long id;

    @Column(name = "name", nullable = false ,unique = true)
    private String name;

    @Column(name = "description")
    private String description;

    @Setter(AccessLevel.NONE)
    @ManyToMany(fetch = FetchType.LAZY)
    @JoinTable(name = "roles_permissions",
    joinColumns = @JoinColumn(name = "role_id"),
    inverseJoinColumns = @JoinColumn(name = "permission_id"))
    private Set<PermissionModel> permissions = new HashSet<>();

    @Setter(AccessLevel.NONE)
    @ManyToMany(mappedBy = "roles")
    private Set<UserModel> users = new HashSet<>();
    
    public void addPermission(PermissionModel permission) {
    	this.permissions.add(permission);
    	permission.getRoles().add(this);
    }
    
    public void removePermission(PermissionModel permission) {
    	this.permissions.remove(permission);
    	permission.getRoles().remove(this);
    }
}
